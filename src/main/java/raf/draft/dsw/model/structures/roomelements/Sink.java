package raf.draft.dsw.model.structures.roomelements;

import raf.draft.dsw.model.nodes.DraftNode;

public class Sink extends RoomElement {
    public Sink(Sink source) {
        super(source.getParent());
    }

    public Sink( DraftNode parent) {
        super( parent);
    }

    @Override
    public Prototype clone() {
        return new Sink(this);
    }
}
