package raf.draft.dsw.controller.state.concrete;

import raf.draft.dsw.controller.state.State;
import raf.draft.dsw.gui.swing.view.RoomView;
import raf.draft.dsw.gui.swing.view.painters.PainterElement;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.structures.roomelements.RoomElement;

import java.awt.*;
import java.awt.event.MouseEvent;

public class SelectState implements State {
    private Rectangle selectionRectangle = null;
    private Rectangle  checkRectangle = null;
    private Point startPoint = null;

    @Override
    public void onMouseClick(Point p, RoomView roomView) {
        for(DraftNode dr: roomView.getRoom().getChildren()){

            ((RoomElement) dr).setSelected(false);
        }
        roomView.getRoom().getSelectedElements().clear();
        for(DraftNode dr: roomView.getRoom().getChildren()){
            int locx =((RoomElement)dr).getLocationXinCm();
            int locy =((RoomElement)dr).getLocationYinCm();
            int dimx =((RoomElement)dr).getDimensionXinCm();
            int dimy =((RoomElement)dr).getDimensionYinCm();
            if (p.getX() >= locx && p.getX() <= locx + dimx &&
                    p.getY() >= locy && p.getY() <= locy + dimy) {
                System.out.println("Kliknuli ste na element na poziciji: " +
                        "x=" + locx + ", y=" + locy);
                ((RoomElement) dr).setSelected(true);
                roomView.getRoom().getSelectedElements().add((RoomElement) dr);
                return;
            }
        }
    }

    @Override
    public void handleMouseWheel(RoomView roomView, double location) {

    }

    @Override
    public void handleMouseDrag(RoomView roomView, Point p) {
        for(DraftNode dr: roomView.getRoom().getChildren()){

            ((RoomElement) dr).setSelected(false);
        }
        Point endPoint = p;
        int x = Math.min(startPoint.x, endPoint.x);
        int y = Math.min(startPoint.y, endPoint.y);
        int width = Math.abs(startPoint.x - endPoint.x);
        int height = Math.abs(startPoint.y - endPoint.y);
        checkRectangle.setBounds(x, y, width, height);
        selectionRectangle.setBounds((int) (x*roomView.getRoom().getScaleCmToPx()), (int) (y*roomView.getRoom().getScaleCmToPx()), (int) (width*roomView.getRoom().getScaleCmToPx()), (int) (height*roomView.getRoom().getScaleCmToPx()));

        roomView.getRoom().setSelectRectangle(selectionRectangle);
    }

    @Override
    public void mousePressed(RoomView roomView,Point p) {
        startPoint = p;
        selectionRectangle = new Rectangle();
        checkRectangle = new Rectangle();
    }

    @Override
    public void mouseReleased(RoomView roomView, Point p) {
        roomView.getRoom().getSelectedElements().clear();
        for(DraftNode dr: roomView.getRoom().getChildren()){

            ((RoomElement) dr).setSelected(false);
        }
        for(DraftNode dr: roomView.getRoom().getChildren()){
            int locx =((RoomElement)dr).getLocationXinCm();
            int locy =((RoomElement)dr).getLocationYinCm();
            int dimx =((RoomElement)dr).getDimensionXinCm();
            int dimy =((RoomElement)dr).getDimensionYinCm();
            Rectangle elementBounds = new Rectangle(locx, locy, dimx, dimy);

            // Provera da li pravougaonik selekcije sadrži ili se preklapa sa elementom
            if (checkRectangle.intersects(elementBounds)) {
                ((RoomElement) dr).setSelected(true);
                roomView.getRoom().getSelectedElements().add((RoomElement) dr);
            }
        }
        selectionRectangle = null;
        checkRectangle = null;
        roomView.getRoom().setSelectRectangle(selectionRectangle);
        System.out.println(roomView.getRoom().getSelectedElements());

    }
}
