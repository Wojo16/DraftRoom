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
            Point newPoint = newPoints.get(roomElement);
            roomElement.setLocationX(newPoint.x);
            roomElement.setLocationY(newPoint.y);
        }
        roomView.repaint();
    }

    @Override
    public void undoCommand() {
        for(RoomElement roomElement : roomElements) {
            Point oldPoint = oldPoints.get(roomElement);
            roomElement.setLocationX(oldPoint.x);
            roomElement.setLocationY(oldPoint.y);
        }
        roomView.repaint();
    }
}
