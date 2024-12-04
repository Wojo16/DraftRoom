package raf.draft.dsw.model.structures.roomelements;

import raf.draft.dsw.model.nodes.DraftNode;

public class WashingMachine extends RoomElement {
    public WashingMachine( DraftNode parent) {
        super( parent);
    }

    public WashingMachine(WashingMachine source) {
        super(source.getParent());
    }

    @Override
    public Prototype clone() {
        return new WashingMachine(this);
    }
}
