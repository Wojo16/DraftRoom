package raf.draft.dsw.model.structures.roomelements;

import raf.draft.dsw.model.nodes.DraftNode;

public class Toilet extends RoomElement {
    public Toilet(DraftNode parent) {
        super( "Toilet",parent);
    }
    public Toilet(){
        super();
    }
    public Toilet(Toilet source) {
        super(source);
    }

    @Override
    public RoomElement clone() {
        return new Toilet(this);
    }
}
