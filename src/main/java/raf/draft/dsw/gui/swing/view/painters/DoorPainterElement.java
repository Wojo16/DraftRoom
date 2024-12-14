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
        g2d.drawArc(roomElement.getLocationX(), roomElement.getLocationY() , roomElement.getDimensionX()*2, roomElement.getDimensionY()*2, 90, 90);

        // Linija od središta luka ka desno (do zida)
        int centerX = roomElement.getLocationX()+ roomElement.getDimensionX();
        int lineEndX = roomElement.getLocationY() + roomElement.getDimensionX(); // Dužina linije
        g2d.drawLine(centerX, roomElement.getLocationY(), centerX, lineEndX);
        if(roomElement.isSelected()){
            g2d.setColor(Color.blue); // Boja selekcije
            float[] dashPattern = {10, 5}; // 10 piksela crta, 5 piksela razmak
            g2d.setStroke(new BasicStroke(
                    1,                      // Debljina linije
                    BasicStroke.CAP_BUTT,   // Oblik završetka linije
                    BasicStroke.JOIN_MITER, // Stil spojeva
                    10.0f,                  // Miter ograničenje
                    dashPattern,            // Uzorak za crtanje
                    0.0f                    // Početna faza crtanja
            ));
            g2d.drawRect(roomElement.getLocationX() -4, roomElement.getLocationY() -4,
                    roomElement.getDimensionX() + 8, roomElement.getDimensionY() + 8);
        }
        g2d.setColor(Color.BLACK);
        g2d.setStroke(new BasicStroke(1));
        g2d.setTransform(original);

    }
}
