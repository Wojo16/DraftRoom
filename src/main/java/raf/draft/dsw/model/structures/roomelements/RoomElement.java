package raf.draft.dsw.model.structures.roomelements;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.nodes.Leaf;
import raf.draft.dsw.model.structures.Room;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public abstract class RoomElement extends Leaf implements Prototype {
    @JsonIgnore
    static int counter = 0;
    @JsonIgnore
    private int cloneCounter = 0;
    private int rotation; //0 to 3
    private int locationX, locationY;
    private int dimensionX, dimensionY;
    @JsonIgnore
    private boolean selected = false;
    private final int offset = 20;
    @JsonIgnore
    private int initialLocationX;
    @JsonIgnore
    int initialLocationY;

    @JsonIgnore
    public void setInitialPosition() {
        this.initialLocationX = this.locationX;
        this.initialLocationY = this.locationY;
    }

    @JsonIgnore
    // Resetovanje na početnu poziciju
    public void resetToInitialPosition() {
        this.locationX = this.initialLocationX;
        this.locationY = this.initialLocationY;
    }

    public RoomElement(String s, DraftNode parent) {
        super(s + " " + RoomElement.counter(), parent);

    }

    public RoomElement() {
        super(null, null);
    }

    public RoomElement(RoomElement source) {
        super(source.getIme() + " clone(" + source.cloneCount() + ")", source.getParent());
        this.rotation = source.getRotation();
        this.locationX = source.getLocationXinCm();
        this.locationY = source.getLocationYinCm();
        this.dimensionX = source.getDimensionXinCm();
        this.dimensionY = source.getDimensionYinCm();
    }


    public static int counter() {
        return counter++;
    }

    public int cloneCount() {
        return cloneCounter++;
    }

    @Override
    public Prototype clone() {
        try {
            return (RoomElement) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError("Clone not supported"); // Ovo neće biti pozvano
        }
    }

    public void setLocationX(int locationX) {
        this.locationX = locationX;
    }

    public void setLocationY(int locationY) {
        this.locationY = locationY;
    }

    public void setDimensionX(int dimensionX) {
        this.dimensionX = dimensionX;
    }

    public void setDimensionY(int dimensionY) {
        this.dimensionY = dimensionY;
    }

    @JsonIgnore
    public boolean isSelected() {
        return selected;
    }

    @JsonIgnore
    public void setSelected(boolean selected) {
        this.selected = selected;
    }

    @JsonIgnore
    public int getLocationX() {
        return (int) (this.locationX * ((Room) getParent()).getScaleCmToPx());
    }

    @JsonIgnore
    public int getLocationY() {
        return (int) (this.locationY * ((Room) getParent()).getScaleCmToPx());
    }

    @JsonIgnore
    public int getDimensionX() {
        return (int) (this.dimensionX * ((Room) getParent()).getScaleCmToPx());
    }

    @JsonIgnore
    public int getDimensionY() {
        return (int) (this.dimensionY * ((Room) getParent()).getScaleCmToPx());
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

    public void setLocationXinCm(int locationXinCm) {
        this.locationX = locationXinCm;
    }

    public void setLocationYinCm(int locationYinCm) {
        this.locationY = locationYinCm;
    }

    public void setDimensionXinCm(int dimensionXinCm) {
        this.dimensionX =dimensionXinCm;
    }
    public void setDimensionYinCm(int dimensionYinCm){
        this.dimensionY = dimensionYinCm;
    }
}
