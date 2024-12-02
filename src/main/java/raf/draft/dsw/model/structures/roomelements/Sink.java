package raf.draft.dsw.model.structures.roomelements;

import raf.draft.dsw.model.nodes.DraftNode;

public class Sink extends RoomElement {
    public Sink(Sink source) {
        super(source.getIme(),source.getParent());
    }

    public Sink(String ime, DraftNode parent) {
        super(ime, parent);
    }

    @Override
    public RoomElement clone() {
        return new Sink(this);
    }
}
