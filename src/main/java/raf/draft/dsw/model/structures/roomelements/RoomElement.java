package raf.draft.dsw.model.structures.roomelements;

import lombok.Getter;
import lombok.Setter;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.nodes.Leaf;
@Getter
@Setter
public abstract class RoomElement extends Leaf implements Prototype {
    private static int counter =0;
    private int rotation;//0 to 3
    private int locationX,locationY;
    private int dimensionX, dimensionY;

    public RoomElement(RoomElement source) {
        super(source.getIme(),source.getParent());
        this.rotation = source.getRotation();
        this.locationX = source.getLocationX();
        this.locationY = source.getLocationY();
        this.dimensionX = source.getDimensionX();
        this.dimensionY = source.getDimensionY();
    }

    public RoomElement(String ime, DraftNode parent) {
        super(ime, parent);
    }
    public static int counter(){
        return counter++;
    }
    public abstract RoomElement clone();

}
