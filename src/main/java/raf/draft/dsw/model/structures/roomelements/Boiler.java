package raf.draft.dsw.model.structures.roomelements;

import raf.draft.dsw.model.nodes.DraftNode;

public class Boiler extends RoomElement {
    public Boiler(DraftNode parent) {
        super("Boiler",parent);
    }

    public Boiler(Boiler source) {
        super(source);
    }
    public Boiler(){
        super();
    }
    @Override
    public Prototype clone() {
        return new Boiler(this);
    }
}
