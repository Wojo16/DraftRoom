package raf.draft.dsw.model.nodes;

import raf.draft.dsw.model.structures.Building;
import raf.draft.dsw.model.structures.Project;
import raf.draft.dsw.model.structures.Room;

public class DraftNodeFactory {
    public static DraftNode getDraftNode(String type, String name, DraftNode parent) {
        return switch (type.toLowerCase()){
            case "project" -> new Project(name, parent);
            case "building" -> new Building(name, parent);
            case "room" -> new Room(name, parent);
            default -> throw new IllegalArgumentException("Unknown node type: "+type);
        };
    }
}
