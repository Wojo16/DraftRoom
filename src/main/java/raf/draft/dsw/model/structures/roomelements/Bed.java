package raf.draft.dsw.model.structures.roomelements;

import lombok.Getter;
import lombok.Setter;
import raf.draft.dsw.model.nodes.DraftNode;

@Getter@Setter
public class Bed extends RoomElement {
    int cloneCounter;
    public Bed(DraftNode parent) {
        super("Bed",parent);
        cloneCounter=0;
    }

    public Bed(Bed source) {
        super(source);
    }

    public Bed() {
        super();
    }

    @Override
    public Prototype clone() {
        return new Bed(this);
    }
}
