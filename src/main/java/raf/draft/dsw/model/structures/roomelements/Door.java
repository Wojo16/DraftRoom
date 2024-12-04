package raf.draft.dsw.model.structures.roomelements;

import raf.draft.dsw.model.nodes.DraftNode;

public class Door extends RoomElement {
    public Door(DraftNode parent) {
        super( parent);
    }

    public Door(Door source) {
        super( source.getParent());
    }

    @Override
    public Prototype clone() {
        return new Door(this);
    }
}
