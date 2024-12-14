package raf.draft.dsw.model.structures.roomelements;

import raf.draft.dsw.gui.swing.view.RoomToolBar;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.structures.Room;

public class ElementFactory {
    public static RoomElement getRoomElement(String type, DraftNode parent) {
        return switch (type.toLowerCase()){
            case "bed" -> new Bed(parent);
            case "bath" -> new Bath(parent);
            case "boiler" -> new Boiler(parent);
            case "door" -> new Door(parent);
            case "sink" -> new Sink(parent);
            case "table" -> new Table(parent);
            case "toilet" -> new Toilet(parent);
            case "wardrobe" -> new Wardrobe(parent);
            case "washing machine" -> new WashingMachine(parent);
            default -> throw new IllegalArgumentException("Unknown node type: "+type);
        };
    }
}
