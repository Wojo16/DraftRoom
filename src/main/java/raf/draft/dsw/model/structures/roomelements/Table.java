package raf.draft.dsw.model.structures.roomelements;

import raf.draft.dsw.model.nodes.DraftNode;

public class Table extends RoomElement {
    public Table(String ime, DraftNode parent) {
        super(ime, parent);
    }

    public Table(Table source) {
        super(source.getIme(),source.getParent());
    }

    @Override
    public RoomElement clone() {
        return new Table(this);
    }
}
