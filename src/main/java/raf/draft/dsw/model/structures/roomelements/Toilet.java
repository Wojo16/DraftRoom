package raf.draft.dsw.model.structures.roomelements;

import raf.draft.dsw.model.nodes.DraftNode;

public class Toilet extends RoomElement {
    public Toilet(DraftNode parent) {
        super( parent);
    }

    public Toilet(Toilet source) {
        super(source.getParent());
    }

    @Override
    public Prototype clone() {
        return new Toilet(this);
    }
}
