package raf.draft.dsw.gui.swing.view.painters;

import raf.draft.dsw.model.structures.roomelements.RoomElement;

import java.awt.*;

public abstract class Painter {
    RoomElement roomElement;
    public Painter(RoomElement roomElement) {
        this.roomElement = roomElement;
    }
    public abstract void paint(Graphics g);
    protected  void applyTransform(Graphics g) {

    }
    
}
