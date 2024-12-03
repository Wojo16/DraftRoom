package raf.draft.dsw.controller.state.concrete;

import raf.draft.dsw.controller.state.State;
import raf.draft.dsw.core.ApplicationFramework;
import raf.draft.dsw.gui.swing.view.RoomView;

import javax.swing.*;
import java.awt.event.MouseEvent;

public class EditRoomState implements State {
    @Override
    public void onMouseClick(MouseEvent e, RoomView roomView) {
    String heights = JOptionPane.showInputDialog("Unesite visinu");
    String widths = JOptionPane.showInputDialog("Unesite sirinu");
        System.out.println("doslooooo");
    try {
        int height = Integer.parseInt(heights); int width = Integer.parseInt(widths);
        roomView.getRoom().setDimensions(width,height,roomView.getWidth(),roomView.getHeight());
    }catch (NumberFormatException ex) {
        ApplicationFramework.getInstance().getMessageGenerator().generateError("Err");
    }
    }
}
