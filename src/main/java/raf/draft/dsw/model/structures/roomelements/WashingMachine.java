package raf.draft.dsw.model.structures.roomelements;

import raf.draft.dsw.model.nodes.DraftNode;

public class WashingMachine extends RoomElement {
    public WashingMachine( DraftNode parent) {
        super("Washing Machine",parent);
    }
    public WashingMachine(){
        super();
    }
    public WashingMachine(WashingMachine source) {
        super(source);
    }

    @Override
    public Prototype clone() {
        return new WashingMachine(this);
    }
}
