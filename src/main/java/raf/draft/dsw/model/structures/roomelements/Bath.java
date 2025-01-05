package raf.draft.dsw.model.structures.roomelements;

import raf.draft.dsw.model.nodes.DraftNode;

public class Bath extends RoomElement {
    public Bath(Bath source) {
        super(source);
    }
    public Bath(){
        super();
    }
    public Bath( DraftNode parent) {
        super("Bath",parent);
    }

    @Override
    public Prototype clone() {
        return new Bath(this);
    }
}
