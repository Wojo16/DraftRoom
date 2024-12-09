package raf.draft.dsw.model.structures.roomelements;

import lombok.Getter;
import lombok.Setter;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.nodes.Leaf;
import raf.draft.dsw.model.structures.Room;

import javax.swing.*;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public abstract class RoomElement extends Leaf implements Prototype {
    private static int counter =0;
    private int rotation; //0 to 3
    private int locationX,locationY;
    private int locationXinCm, locationYinCm;
    private int dimensionXinCm, dimensionYinCm;
    private int dimensionX, dimensionY;
    private List<Prototype> items = new ArrayList<>();
    private boolean selected = false;
    private final int offset = 20;
    private int initialLocationX;
    private int initialLocationY;
    public void setInitialPosition() {
        this.initialLocationX = this.locationX;
        this.initialLocationY = this.locationY;
    }

    // Resetovanje na početnu poziciju
    public void resetToInitialPosition() {
        this.locationX = this.initialLocationX;
        this.locationY = this.initialLocationY;
    }
    public RoomElement(DraftNode parent) {
        super(""+ RoomElement.counter(),parent);
    }

    public RoomElement(RoomElement source) {
        super(source.getIme(),source.getParent());
        this.rotation = source.getRotation();
        this.locationX = source.getLocationXinCm();
        this.locationY = source.getLocationYinCm();
        this.dimensionX = source.getDimensionXinCm();
        this.dimensionY = source.getDimensionYinCm();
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

    public static int counter(){
        return counter++;
    }
    public abstract Prototype clone();

    public int getLocationX() {
        return (int)(this.locationX*((Room)getParent()).getScaleCmToPx());
    }

    public int getLocationY() {
        return (int)(this.locationY*((Room)getParent()).getScaleCmToPx());
    }

    public int getDimensionX() {
        return (int)(this.dimensionX*((Room)getParent()).getScaleCmToPx());
    }

    public int getDimensionY() {
        return (int)(this.dimensionY*((Room)getParent()).getScaleCmToPx());
    }

    public int getLocationXinCm() {
        return locationX;
    }

    public int getLocationYinCm() {
        return locationY;
    }

    public int getDimensionXinCm() {
        return dimensionX;
    }

    public int getDimensionYinCm() {
        return dimensionY;
    }
}
