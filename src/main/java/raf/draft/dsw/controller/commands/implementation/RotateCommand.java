package raf.draft.dsw.controller.commands.implementation;

import raf.draft.dsw.controller.commands.Command;
import raf.draft.dsw.model.structures.Room;
import raf.draft.dsw.model.structures.roomelements.RoomElement;

import java.util.ArrayList;
import java.util.List;

public class RotateCommand extends Command {
    private Room room;
    private List<RoomElement> elements ;
    private int rotation;
    public RotateCommand(Room room,  int rotation) {
        this.room = room;
        this.elements =new ArrayList<>(room.getSelectedElements());
        this.rotation = rotation;
    }

    @Override
    public void doCommand() {
     room.rotateElement(elements,rotation);
    }

    @Override
    public void undoCommand() {
     room.rotateElement(elements,-rotation);
    }
}
