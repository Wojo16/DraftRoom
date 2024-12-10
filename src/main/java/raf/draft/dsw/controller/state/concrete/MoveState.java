package raf.draft.dsw.controller.state.concrete;

import raf.draft.dsw.controller.state.State;
import raf.draft.dsw.core.ApplicationFramework;
import raf.draft.dsw.gui.swing.view.RoomView;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.structures.Room;
import raf.draft.dsw.model.structures.roomelements.RoomElement;

import java.awt.*;
import java.awt.event.MouseEvent;

import static java.awt.geom.Path2D.intersects;
import static java.awt.geom.Rectangle2D.intersect;

public class MoveState implements State {

    int deltaY, deltaX;
    private Point initialMousePoint; // Početna tačka miša
    private boolean isDraggingRoom; // Da li korisnik pomera sobu ili elemente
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
            System.out.println("vuce");
        }
        roomView.repaint(); // Live iscrtavanje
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
        boolean sticked = false;
        for (DraftNode el : roomView.getRoom().getChildren()) {
            RoomElement element = (RoomElement) el;
            Room room = roomView.getRoom();
            int roomWidth = room.getDimX();
            int roomHeight = room.getDimY();

            element.setLocationX(element.getLocationXinCm() + deltaX);
            element.setLocationY(element.getLocationYinCm() + deltaY);
            if (element.getLocationX() < 0) {
                element.setLocationX(0);
            }
            if (element.getLocationX() + element.getDimensionX() > roomWidth*room.getScaleCmToPx()) {
                element.setLocationX((roomWidth - element.getDimensionXinCm()));
            }
            if (element.getLocationY() < 0) {
                element.setLocationY(0);
            }
            if (element.getLocationY() + element.getDimensionY() > roomHeight *room.getScaleCmToPx()) {
                element.setLocationY((roomHeight - element.getDimensionYinCm()));
            }
        }
        initialMousePoint = p;
    }

    @Override
    public void mousePressed(RoomView roomView,Point p) {
        isDraggingRoom = roomView.getRoom().getSelectedElements().isEmpty(); // Pomeramo sobu
        initialMousePoint = p; // Postavljamo početnu tačku
        for (RoomElement element : roomView.getRoom().getSelectedElements()) {
            element.setInitialPosition();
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
                        .generateError("Elementi se seku, akcija poništena!");
            }
        }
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
