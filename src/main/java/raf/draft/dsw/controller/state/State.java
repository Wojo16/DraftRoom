package raf.draft.dsw.controller.state;

import raf.draft.dsw.gui.swing.view.RoomView;

import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseWheelEvent;

public interface State {
    void onMouseClick(Point point, RoomView roomView);
    void handleMouseWheel(RoomView roomView,double location);
    void handleMouseDrag(RoomView roomView,Point point);
    void mousePressed(RoomView roomView,Point p);
    void mouseReleased(RoomView roomView, Point p);

}
