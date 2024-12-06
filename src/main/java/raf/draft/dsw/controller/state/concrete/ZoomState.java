package raf.draft.dsw.controller.state.concrete;

import raf.draft.dsw.controller.state.State;
import raf.draft.dsw.gui.swing.view.RoomView;

import java.awt.*;
import java.awt.event.MouseEvent;

public class ZoomState implements State {

    @Override
    public void onMouseClick(Point point, RoomView roomView) {
        System.out.println("ZoomState.onMouseClick");
    }

    @Override
    public void handleMouseWheel(RoomView roomView, double location) {
        double zoomFactorPerStep = 0.1; // sensitivity
        double zoomChange = 1 + location * zoomFactorPerStep;
        if (zoomChange > 0) {
            double scaleFactor = roomView.getRoom().getScale();
            scaleFactor *= zoomChange;
            roomView.getRoom().setScale(scaleFactor);
            roomView.repaint();
        }
    }

    @Override
    public void handleMouseDrag(RoomView roomView, Point point) {

    }

    @Override
    public void mousePressed(Point p) {

    }

    @Override
    public void mouseReleased(RoomView roomView, Point p) {

    }


}

