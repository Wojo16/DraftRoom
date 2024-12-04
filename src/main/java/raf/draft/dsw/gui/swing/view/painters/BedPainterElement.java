package raf.draft.dsw.gui.swing.view.painters;

import raf.draft.dsw.model.structures.roomelements.Bed;
import raf.draft.dsw.model.structures.roomelements.RoomElement;

import java.awt.*;

public class BedPainterElement extends PainterElement {
    public BedPainterElement(RoomElement roomElement) {
        super(roomElement);
    }

    @Override
    public void paint(Graphics g) {

        Graphics2D g2d = (Graphics2D) g;
        g2d.drawRect(roomElement.getLocationX(), roomElement.getLocationY(), roomElement.getDimensionX(),roomElement.getDimensionY());
        int pillowWidth = roomElement.getDimensionX() / 3; // Jastuk zauzima trećinu širine kreveta
        int pillowHeight = roomElement.getDimensionY() / 4; // Jastuk zauzima četvrtinu visine kreveta
        int pillowX = roomElement.getLocationX() + (roomElement.getDimensionX() - pillowWidth) / 2; // Centriranje jastuka horizontalno
        int pillowY = roomElement.getLocationY(); // Jastuk na vrhu kreveta
        g.drawRect(pillowX, pillowY, pillowWidth, pillowHeight);
        applyTransform(g2d);

    }
}
