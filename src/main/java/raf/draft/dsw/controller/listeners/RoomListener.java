package raf.draft.dsw.controller.listeners;

import raf.draft.dsw.gui.swing.view.MainFrame;
import raf.draft.dsw.gui.swing.view.RoomView;
import raf.draft.dsw.model.structures.Room;

import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseWheelEvent;
import java.awt.event.MouseWheelListener;

public class RoomListener extends MouseAdapter  {

    private RoomView roomView;

    public RoomListener(RoomView roomView) {
        this.roomView = roomView;
    }
    public Point calcuateScaledCord(Point p){
        Room room = roomView.getRoom();
        double scaleFactor = room.getScale();
        int scaledWidth = (int) (room.getDimX() * scaleFactor);
        int scaledHeight = (int) (room.getDimY() * scaleFactor);
        int translateX = (roomView.getWidth() - scaledWidth) / 2;
        int translateY = (roomView.getHeight() - scaledHeight) / 2;
        int adjustedX = (int) p.getX() - translateX;
        int adjustedY = (int) p.getY() - translateY;

        int logicalX = (int) (adjustedX / scaleFactor);
        int logicalY = (int) (adjustedY / scaleFactor);
        return new Point(logicalX, logicalY);
    }
    @Override
    public void mouseClicked(MouseEvent e) {
        Room room = roomView.getRoom();

        MainFrame.getInstance().getProjectView().onMouseClick(roomView, calcuateScaledCord(e.getPoint()));
    }

    @Override
    public void mousePressed(MouseEvent e) {
        MainFrame.getInstance().getProjectView().onMousePresed(roomView,calcuateScaledCord(e.getPoint()));
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        MainFrame.getInstance().getProjectView().onMouseReleased(roomView,calcuateScaledCord(e.getPoint()));
    }

    @Override
    public void mouseWheelMoved(MouseWheelEvent e) {
        MainFrame.getInstance().getProjectView().onMouseWheel(roomView, e.getPreciseWheelRotation() * (-1));
    }

    @Override
    public void mouseDragged(MouseEvent e) {
        MainFrame.getInstance().getProjectView().onMouseDrag(roomView,calcuateScaledCord(e.getPoint()));
    }

    @Override
    public void mouseMoved(MouseEvent e) {
        super.mouseMoved(e);
    }
}
