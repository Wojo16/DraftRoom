package raf.draft.dsw.controller.commands.implementation;

import raf.draft.dsw.controller.commands.Command;
import raf.draft.dsw.gui.swing.view.RoomView;
import raf.draft.dsw.model.structures.roomelements.RoomElement;

import java.awt.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MoveCommand extends Command {
    private RoomView roomView;
    private List<RoomElement> roomElements;
    private Map<RoomElement,Point> oldPoints;
    private Map<RoomElement,Point> newPoints;

    public MoveCommand(RoomView roomView, List<RoomElement> roomElements, Map<RoomElement,Point> oldPoints, Map<RoomElement,Point> newPoints) {
        this.roomView = roomView;
        this.roomElements = new ArrayList<>(roomElements);
        this.oldPoints = new HashMap<>(oldPoints);
        this.newPoints = new HashMap<>(newPoints);
    }

    @Override
    public void doCommand() {
        for(RoomElement roomElement : roomElements) {
            roomElement.setLocationX(newPoints.get(roomElement).x);
            roomElement.setLocationY(newPoints.get(roomElement).y);
        }
        roomView.repaint();
    }

    @Override
    public void undoCommand() {
        for(RoomElement roomElement : roomElements) {
            roomElement.setLocationX(oldPoints.get(roomElement).x);
            roomElement.setLocationY(oldPoints.get(roomElement).y);
        }
        roomView.repaint();
    }
}
