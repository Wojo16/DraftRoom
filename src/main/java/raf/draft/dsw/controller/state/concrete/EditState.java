package raf.draft.dsw.controller.state.concrete;

import raf.draft.dsw.controller.commands.implementation.EditCommand;
import raf.draft.dsw.controller.state.State;
import raf.draft.dsw.core.ApplicationFramework;
import raf.draft.dsw.gui.swing.view.MainFrame;
import raf.draft.dsw.gui.swing.view.RoomView;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.structures.roomelements.RoomElement;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;

public class EditState implements State {

    @Override
    public void onMouseClick(Point p, RoomView roomView) {
        for(DraftNode dr: roomView.getRoom().getChildren()){
            int locx =((RoomElement)dr).getLocationXinCm();
            int locy =((RoomElement)dr).getLocationYinCm();
            int dimx =((RoomElement)dr).getDimensionXinCm();
            int dimy =((RoomElement)dr).getDimensionYinCm();
            int rotation=((RoomElement)dr).getRotation();
            if (p.getX() >= locx && p.getX() <= locx + dimx &&
                    p.getY() >= locy && p.getY() <= locy + dimy) {
                JTextField widthField = new JTextField(String.valueOf(dimx));
                JTextField heightField = new JTextField(String.valueOf(dimy));
                JTextField locY = new JTextField(String.valueOf(locy));
                JTextField locX = new JTextField(String.valueOf(locx));
                JTextField rotationField = new JTextField(String.valueOf(rotation));

                Object[] message = {
                        "Kordinata x:", locX,
                        "Kordinata y:", locY,
                        "Width:", heightField,
                        "Height:", widthField,
                        "Rotation", rotationField
                };

                int option = JOptionPane.showConfirmDialog(null, message,
                        "Edit Element Properties", JOptionPane.OK_CANCEL_OPTION);

                if (option == JOptionPane.OK_OPTION) {
                    try {
                        int newWidth = Integer.parseInt(widthField.getText());
                        int newHeight = Integer.parseInt(heightField.getText());
                        int newLocX = Integer.parseInt(locX.getText());
                        int newLocY = Integer.parseInt(locY.getText());
                        int newRotation = Integer.parseInt(rotationField.getText());
                        ((RoomElement)dr).setDimensionX(newWidth);
                        ((RoomElement)dr).setDimensionY(newHeight);
                        ((RoomElement)dr).setLocationX(newLocX);
                        ((RoomElement)dr).setLocationY(newLocY);
                        ((RoomElement)dr).setRotation(newRotation);

                        roomView.repaint();

                        EditCommand editCommand = new EditCommand(roomView, (RoomElement) dr,locx,locy,dimx,dimy,rotation);
                        ApplicationFramework.getInstance().getGui().getCommandManager().addCommand(editCommand);
                    } catch (NumberFormatException ex) {
                        JOptionPane.showMessageDialog(null, "Please enter valid numbers.",
                                "Invalid Input", JOptionPane.ERROR_MESSAGE);
                    }
                }
                roomView.getRoom().getSelectedElements().add((RoomElement) dr);
                return;
            }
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
