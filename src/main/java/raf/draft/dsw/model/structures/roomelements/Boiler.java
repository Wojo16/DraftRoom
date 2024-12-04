package raf.draft.dsw.model.structures.roomelements;

import raf.draft.dsw.model.nodes.DraftNode;

public class Boiler extends RoomElement {
    public Boiler(DraftNode parent) {
        super( parent);
    }

    public Boiler(Boiler source) {
        super( source.getParent());
    }

    @Override
    public Prototype clone() {
        return new Boiler(this);
    }
}
