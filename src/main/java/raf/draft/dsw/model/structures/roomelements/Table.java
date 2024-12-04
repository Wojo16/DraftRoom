package raf.draft.dsw.model.structures.roomelements;

import raf.draft.dsw.model.nodes.DraftNode;

public class Table extends RoomElement {
    public Table(DraftNode parent) {
        super( parent);
    }

    public Table(Table source) {
        super(source.getParent());
    }

    @Override
    public Prototype clone() {
        return new Table(this);
    }
}
