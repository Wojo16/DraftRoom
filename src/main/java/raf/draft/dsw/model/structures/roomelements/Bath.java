package raf.draft.dsw.model.structures.roomelements;

import raf.draft.dsw.model.nodes.DraftNode;

public class Bath extends RoomElement {
    public Bath(Bath source) {
        super(source.getIme(),source.getParent());
    }

    public Bath(String ime, DraftNode parent) {
        super(ime, parent);
    }

    @Override
    public RoomElement clone() {
        return new Bath(this);
    }

}
