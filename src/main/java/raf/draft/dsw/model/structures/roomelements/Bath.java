package raf.draft.dsw.model.structures.roomelements;

import raf.draft.dsw.model.nodes.DraftNode;

public class Bath extends RoomElement {
    public Bath(Bath source) {
        super(source.getParent());
    }

    public Bath( DraftNode parent) {
        super(parent);
    }

    @Override
    public Prototype clone() {
        return new Bath(this);
    }

}
