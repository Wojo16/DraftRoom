package raf.draft.dsw.model.structures.roomelements;

import raf.draft.dsw.model.nodes.DraftNode;

public class Toilet extends RoomElement {
    public Toilet(String ime, DraftNode parent) {
        super(ime, parent);
    }

    public Toilet(Toilet source) {
        super(source.getIme(), source.getParent());
    }

    @Override
    public RoomElement clone() {
        return new Toilet(this);
    }
}
