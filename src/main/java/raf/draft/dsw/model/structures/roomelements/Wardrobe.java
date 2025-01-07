package raf.draft.dsw.model.structures.roomelements;

import raf.draft.dsw.model.nodes.DraftNode;

public class Wardrobe extends RoomElement {
    public Wardrobe( DraftNode parent) {
        super("Wardrobe", parent);
    }
    public Wardrobe(){
        super();
    }
    public Wardrobe(Wardrobe source ) {
        super(source);
    }

    @Override
    public Prototype clone() {
        return new Wardrobe(this);
    }
}
