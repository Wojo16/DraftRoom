package raf.draft.dsw.model.structures.roomelements;

import raf.draft.dsw.model.nodes.DraftNode;

public class Boiler extends RoomElement {
    public Boiler(String ime, DraftNode parent) {
        super(ime, parent);
    }

    public Boiler(Boiler source) {
        super(source.getIme(), source.getParent());
    }

    @Override
    public RoomElement clone() {
        return new Boiler(this);
    }
}
