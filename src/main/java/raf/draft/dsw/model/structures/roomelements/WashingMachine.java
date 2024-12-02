package raf.draft.dsw.model.structures.roomelements;

import raf.draft.dsw.model.nodes.DraftNode;

public class WashingMachine extends RoomElement {
    public WashingMachine(String ime, DraftNode parent) {
        super(ime, parent);
    }

    public WashingMachine(WashingMachine source) {
        super(source.getIme(), source.getParent());
    }

    @Override
    public RoomElement clone() {
        return new WashingMachine(this);
    }
}
