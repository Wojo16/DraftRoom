package raf.draft.dsw.model.structures.roomelements;

import raf.draft.dsw.model.nodes.DraftNode;

public class Sink extends RoomElement {
    public Sink(Sink source) {
        super(source);
    }
    public Sink(){
        super();
    }
    public Sink( DraftNode parent) {
        super("Sink",parent);
    }

    @Override
    public Prototype clone() {
        return new Sink(this);
    }
}
