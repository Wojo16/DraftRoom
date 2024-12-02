package raf.draft.dsw.model.structures.roomelements;

import raf.draft.dsw.model.nodes.DraftNode;

public class Wardrobe extends RoomElement {
    public Wardrobe(String ime, DraftNode parent) {
        super(ime, parent);
    }

    public Wardrobe(Wardrobe source ) {
        super(source.getIme(), source.getParent());
    }

    @Override
    public RoomElement clone() {
        return new Wardrobe(this);
    }
}
