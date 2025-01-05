package raf.draft.dsw.model.structures.roomelements;

import raf.draft.dsw.model.nodes.DraftNode;

public class Table extends RoomElement {
    public Table(DraftNode parent) {
        super("Table", parent);
    }
    public Table(){
        super();
    }
    public Table(Table source) {
        super(source);
    }

    @Override
    public Prototype clone() {
        return new Table(this);
    }
}
