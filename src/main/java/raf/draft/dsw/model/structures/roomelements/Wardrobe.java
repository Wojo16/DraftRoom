package raf.draft.dsw.model.structures.roomelements;

import raf.draft.dsw.model.nodes.DraftNode;

public class Wardrobe extends RoomElement {
    public Wardrobe( DraftNode parent) {
        super( parent);
    }

    public Wardrobe(Wardrobe source ) {
        super(source.getParent());
    }

    @Override
    public Prototype clone() {
        return new Wardrobe(this);
    }
}
