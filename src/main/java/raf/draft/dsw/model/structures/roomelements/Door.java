package raf.draft.dsw.model.structures.roomelements;

import raf.draft.dsw.model.nodes.DraftNode;

public class Door extends RoomElement {
    public Door(String ime, DraftNode parent) {
        super(ime, parent);
    }

    public Door(Door source) {
        super(source.getIme(), source.getParent());
    }

    @Override
    public RoomElement clone() {
        return new Door(this);
    }
}
