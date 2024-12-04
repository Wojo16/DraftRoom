package raf.draft.dsw.gui.swing.view.painters;

import raf.draft.dsw.model.structures.Room;
import raf.draft.dsw.model.structures.roomelements.RoomElement;

import java.awt.*;
import java.awt.geom.AffineTransform;

public abstract class PainterElement {
    RoomElement roomElement;
    public PainterElement(RoomElement roomElement) {
        this.roomElement = roomElement;
    }
    public abstract void paint(Graphics g);
    protected  void applyTransform(Graphics2D g) {
        AffineTransform transform = new AffineTransform();
        //transform.translate(roomElement.getLocationX(), roomElement.getLocationY());
        double scale = ((Room)(roomElement.getParent())).getScale();
        //transform.scale(scale, scale);
        //double centerX = roomElement.getDimensionX() / 2.0;
        //double centerY = roomElement.getDimensionY() / 2.0;
        //transform.rotate(Math.toRadians(roomElement.getRotation()), centerX, centerY);
        g.transform(transform);

    }
    
}
