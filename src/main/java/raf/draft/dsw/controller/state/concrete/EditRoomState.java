package raf.draft.dsw.controller.state.concrete;

import raf.draft.dsw.controller.state.State;
import raf.draft.dsw.core.ApplicationFramework;
import raf.draft.dsw.gui.swing.view.RoomView;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;

public class EditRoomState implements State {
    @Override
    public void onMouseClick(Point p, RoomView roomView) {
     if(roomView.getRoom().isRoomsetted()){
         ApplicationFramework.getInstance().getMessageGenerator().generateError("Dimensions alredy set");
         return;
     }
        String widths = JOptionPane.showInputDialog("Unesite sirinu");
    String heights = JOptionPane.showInputDialog("Unesite visinu");
    try {
        int height = Integer.parseInt(heights);
        int width = Integer.parseInt(widths);
        roomView.getRoom().setDimensions(width,height,roomView.getWidth(),roomView.getHeight());
    }catch (NumberFormatException ex) {
        ApplicationFramework.getInstance().getMessageGenerator().generateError("greskasoba");
    }
    }

    @Override
    public void handleMouseWheel(RoomView roomView, double location) {

    }

    @Override
    public void handleMouseDrag(RoomView roomView, Point point) {

    }

    @Override
    public void mousePressed(RoomView roomView,Point p) {

    }

    @Override
    public void mouseReleased(RoomView roomView, Point p) {

    }


}
