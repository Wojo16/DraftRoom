package raf.draft.dsw.model.structures.roomelements;

import lombok.Getter;
import lombok.Setter;
import raf.draft.dsw.model.nodes.DraftNode;

@Getter@Setter
public class Bed extends RoomElement {
    public Bed(DraftNode parent) {
        super(parent);
    }

    public Bed(Bed source) {
        super( source.getParent());
    }

    @Override
    public Prototype clone() {
        return new Bed(this);
    }
}
