package raf.draft.dsw.controller.commands.implementation;

import raf.draft.dsw.controller.commands.Command;
import raf.draft.dsw.gui.swing.view.RoomView;
import raf.draft.dsw.model.structures.roomelements.RoomElement;

public class EditCommand extends Command {
    RoomView roomView;
    RoomElement roomElement;
    private int oldX, oldY, oldWidth, oldHeight, oldRotate;
    private int newX, newY, newWidth, newHeight, newRotate;

    public EditCommand(RoomView roomView, RoomElement roomElement, int oldX, int oldY, int oldWidth, int oldHeight, int oldRotate) {
        this.roomView = roomView;
        this.roomElement = roomElement;
        this.oldX = oldX;
        this.oldY = oldY;
        this.oldWidth = oldWidth;
        this.oldHeight = oldHeight;
        this.oldRotate = oldRotate;
        this.newX = roomElement.getLocationX();
        this.newY = roomElement.getLocationY();
        this.newWidth = roomElement.getDimensionX();
        this.newHeight = roomElement.getDimensionY();
        this.newRotate = roomElement.getRotation();
    }

    @Override
    public void doCommand() {
        roomElement.setLocationX(newX);
        roomElement.setLocationY(newY);
        roomElement.setDimensionX(newWidth);
        roomElement.setDimensionY(newHeight);
        roomElement.setRotation(newRotate);
        roomView.repaint();
    }

    @Override
    public void undoCommand() {
        roomElement.setLocationX(oldX);
        roomElement.setLocationY(oldY);
        roomElement.setDimensionX(oldWidth);
        roomElement.setDimensionY(oldHeight);
        roomElement.setRotation(oldRotate);
        roomView.repaint();
    }
}
