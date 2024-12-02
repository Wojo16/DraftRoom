package raf.draft.dsw.model.structures.roomelements;

import lombok.Getter;
import lombok.Setter;
import raf.draft.dsw.model.nodes.DraftNode;

@Getter@Setter
public class Bed extends RoomElement {
    Type type = Type.BED;
    public Bed(String ime, DraftNode parent) {
        super(ime, parent);
    }

    public Bed(Bed source) {
        super(source.getIme(), source.getParent());
    }

    @Override
    public Prototype clone() {
        return new Bed(this);
    }
}
