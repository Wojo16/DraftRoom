package raf.draft.dsw.controller.commands.implementation;

import raf.draft.dsw.controller.commands.Command;
import raf.draft.dsw.gui.swing.view.RoomView;
import raf.draft.dsw.model.structures.Room;
import raf.draft.dsw.model.structures.roomelements.RoomElement;

public class ResizeCommand extends Command {
    private RoomView roomView;
    private RoomElement roomElement;
    private final int orgW,orgH,newW,newH;

    public ResizeCommand(int newW, int newH, int orgW, int orgH, RoomElement roomElement, RoomView roomView) {
        this.newW = newW;
        this.newH = newH;
        this.orgH = orgH;
        this.orgW = orgW;
        this.roomElement = roomElement;
        this.roomView = roomView;
    }

    @Override
    public void doCommand() {
        roomElement.setDimensionX(newW);
        roomElement.setDimensionY(newH);
        roomView.repaint();
    }

    @Override
    public void undoCommand() {
        roomElement.setDimensionX(orgW);
        roomElement.setDimensionY(orgH);
        roomView.repaint();

    }
}
