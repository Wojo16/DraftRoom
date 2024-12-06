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
        double rotateAngle = Math.toRadians(roomElement.getRotation()* 90);
        AffineTransform rotation = AffineTransform.getRotateInstance(rotateAngle, roomElement.getLocationX() + (double) roomElement.getDimensionX() / 2, roomElement.getLocationY()+ (double) roomElement.getDimensionY() / 2);
        g.transform(rotation);
    }
    
}
