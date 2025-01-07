package raf.draft.dsw.controller.state.concrete;

import raf.draft.dsw.controller.commands.implementation.MoveCommand;
import raf.draft.dsw.controller.state.State;
import raf.draft.dsw.core.ApplicationFramework;
import raf.draft.dsw.gui.swing.view.RoomView;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.structures.Room;
import raf.draft.dsw.model.structures.roomelements.RoomElement;

import java.awt.*;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static java.awt.geom.Path2D.intersects;
import static java.awt.geom.Rectangle2D.intersect;

public class MoveState implements State {

    int deltaY, deltaX;
    private Point initialMousePoint; // Početna tačka miša
    private boolean isDraggingRoom; // Da li korisnik pomera sobu ili elemente
    private Map<RoomElement,Point> oldPoints = new HashMap<>();
    private Map<RoomElement,Point> newPoints = new HashMap<>();
    @Override
    public void onMouseClick(Point point, RoomView roomView) {

    }

    @Override
    public void handleMouseWheel(RoomView roomView, double location) {

    }

    @Override
    public void handleMouseDrag(RoomView roomView, Point point) {

        if (isDraggingRoom) {
            moveRoom(roomView, point);
        } else {
            moveSelectedElements(roomView, point);
        }
        roomView.repaint();
    }

    private void moveSelectedElements(RoomView roomView, Point p) {
        deltaX = p.x - initialMousePoint.x;
        deltaY = p.y - initialMousePoint.y;

        for (RoomElement element : roomView.getRoom().getSelectedElements()) {
            element.setLocationX(element.getLocationXinCm() + deltaX);
            element.setLocationY(element.getLocationYinCm() + deltaY);
            snapToRoomEdges(element, roomView.getRoom());
        }

        initialMousePoint = p;
    }
    private void snapToRoomEdges(RoomElement element, Room room) {
        int margin = 10; // Margina za lepljenje
        int roomWidth = room.getDimX();
        int roomHeight = room.getDimY();
        if (element.getLocationX() < margin) {
            if(deltaX>0) {return;}
            element.setLocationX(0);
        }
        if (element.getLocationX() + element.getDimensionX() > roomWidth*room.getScaleCmToPx() - margin) {
            if(deltaX<0) {return;}
            element.setLocationX((roomWidth - element.getDimensionXinCm()));
        }
        if (element.getLocationY() < margin) {
            if(deltaY>0){ return ;}
            element.setLocationY(0);

        }
        if (element.getLocationY() + element.getDimensionY() > roomHeight *room.getScaleCmToPx()- margin) {
            if(deltaY<0){ return;}
            element.setLocationY((roomHeight - element.getDimensionYinCm()));
        }
    }

    private void moveRoom(RoomView roomView, Point p) {
        deltaX = p.x - initialMousePoint.x;
        deltaY = p.y - initialMousePoint.y;
        roomView.getRoom().setLocX((roomView.getRoom().getLocX() + deltaX));
        roomView.getRoom().setLocY( (roomView.getRoom().getLocY()+ deltaY));
        for(DraftNode dn : roomView.getRoom().getChildren()) {
            RoomElement element = (RoomElement) dn;
            element.setLocationX(element.getLocationXinCm() + deltaX);
            element.setLocationY(element.getLocationYinCm() + deltaY);
            //newPoints.put(element,new Point(element.getLocationXinCm(), element.getLocationYinCm()));
        }
        initialMousePoint = p;
    }

    @Override
    public void mousePressed(RoomView roomView,Point p) {
        //oldPoint = new Point(((RoomElement)dr).getLocationXinCm(), ((RoomElement)dr).getLocationYinCm());
        isDraggingRoom = roomView.getRoom().getSelectedElements().isEmpty(); // Pomeramo sobu
        initialMousePoint = p; // Postavljamo početnu tačku
        for (RoomElement element : roomView.getRoom().getSelectedElements()) {
            element.setInitialPosition();
            oldPoints.put(element,new Point(element.getLocationXinCm(), element.getLocationYinCm()));
            System.out.println("Press: " + oldPoints.get(element));
        }
    }

    @Override
    public void mouseReleased(RoomView roomView, Point p) {
        if (!isDraggingRoom) {
            // Proveri sudar sa drugim elementima
            if (hasCollision(roomView)) {
                // Resetuj na početnu poziciju
                resetSelectedElements(roomView);
                roomView.repaint();
                ApplicationFramework.getInstance().getMessageGenerator()
                        .generateError("sekuseelementi");
            }
        }
        for (RoomElement element : roomView.getRoom().getSelectedElements()) {
            newPoints.put(element,new Point(element.getLocationXinCm(), element.getLocationYinCm()));
            System.out.println("Release: " + newPoints.get(element));
            System.out.println("--------------------------------");
        }
        MoveCommand moveCommand = new MoveCommand(roomView,roomView.getRoom().getSelectedElements(),oldPoints,newPoints);
        ApplicationFramework.getInstance().getGui().getCommandManager().addCommand(moveCommand);
        oldPoints.clear();
        newPoints.clear();
        initialMousePoint = null;
        isDraggingRoom = false;
    }
    private boolean hasCollision(RoomView roomView) {
        for (RoomElement selected : roomView.getRoom().getSelectedElements()) {
            for (DraftNode dn: roomView.getRoom().getChildren()) {
                RoomElement other = (RoomElement) dn;
                if (selected != other && intersect(selected, other)) {
                    return true; // Sudar postoji
                }
            }
        }
        return false;
    }

    private boolean intersect(RoomElement a, RoomElement b) {
        return a.getLocationX() < b.getLocationX() + b.getDimensionX() &&
                a.getLocationX() + a.getDimensionX() > b.getLocationX() &&
                a.getLocationY() < b.getLocationY() + b.getDimensionY() &&
                a.getLocationY() + a.getDimensionY() > b.getLocationY();
    }
    private void resetSelectedElements(RoomView roomView) {
        for (RoomElement element : roomView.getRoom().getSelectedElements()) {
            element.resetToInitialPosition();
        }
    }

}
