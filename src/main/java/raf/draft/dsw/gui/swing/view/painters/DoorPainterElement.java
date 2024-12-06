package raf.draft.dsw.gui.swing.view.painters;

import raf.draft.dsw.model.structures.roomelements.Bed;
import raf.draft.dsw.model.structures.roomelements.Door;
import raf.draft.dsw.model.structures.roomelements.RoomElement;

import java.awt.*;
import java.awt.geom.AffineTransform;

public class DoorPainterElement extends PainterElement {
    public DoorPainterElement(RoomElement roomElement) {
        super(roomElement);
    }
    @Override
    public void paint(Graphics g) {

        Graphics2D g2d = (Graphics2D) g;
        AffineTransform original = g2d.getTransform();
        applyTransform(g2d);
        g2d.drawArc(roomElement.getLocationX(), roomElement.getLocationY(), roomElement.getDimensionX(), roomElement.getDimensionY(), 90, 90);

        // Linija od središta luka ka desno (do zida)
        int centerX = roomElement.getLocationX()+ roomElement.getDimensionX()/2;
        int centerY = roomElement.getLocationY()+ roomElement.getDimensionY()/2;
        int lineEndX = centerY - roomElement.getDimensionX()/2; // Dužina linije
        g2d.drawLine(centerX, centerY, centerX, lineEndX);
        g2d.setTransform(original);

    }
}
