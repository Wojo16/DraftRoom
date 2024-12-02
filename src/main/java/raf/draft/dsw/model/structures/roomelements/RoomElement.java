package raf.draft.dsw.model.structures.roomelements;

import lombok.Getter;
import lombok.Setter;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.nodes.Leaf;

import javax.swing.*;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public abstract class RoomElement extends Leaf implements Prototype {
    private static int counter =0;
    private int rotation; //0 to 3
    private int locationX,locationY;
    private int dimensionX, dimensionY;
    private List<Prototype> items = new ArrayList<>();
    private final int offset = 20;

    public RoomElement(DraftNode parent) {
        super(""+ RoomElement.counter(),parent);
    }

    public RoomElement(RoomElement source) {
        super(source.getIme(),source.getParent());
        this.rotation = source.getRotation();
        this.locationX = source.getLocationX();
        this.locationY = source.getLocationY();
        this.dimensionX = source.getDimensionX();
        this.dimensionY = source.getDimensionY();
    }

    /*
    public void copySelectedItems() {
        List<Prototype> newItems = new ArrayList<>();
        for (Prototype item : items) {
            Prototype copiedItem = item.clone();
            if (copiedItem instanceof Bed) {
                Bed bed = (Bed) copiedItem;
                bed.setX(bed.getX() + offset);
                bed.setY(bed.getY() + offset);
                newItems.add(bed);
            } else if (copiedItem instanceof Wardrobe) {
                //
            }
        }
        items.addAll(newItems); // Dodajemo nove kopije u listu
        repaint();
    }*/

    public RoomElement(String ime, DraftNode parent) {
        super(ime, parent);
    }
    public static int counter(){
        return counter++;
    }
    public abstract Prototype clone();

}
