package raf.draft.dsw.model.structures.roomelements;

import raf.draft.dsw.model.nodes.DraftNode;

public class Bed extends RoomElement {
    public Bed(String ime, DraftNode parent) {
        super(ime, parent);
    }

    public Bed(Bed source) {
        super(source.getIme(), source.getParent());
    }

    @Override
    public RoomElement clone() {
        return new Bed(this);
    }
}
