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
        Bed bed = (Bed)this.roomElement;
        g2d.drawRect(bed.getLocationX(), bed.getLocationY(), bed.getDimensionX(),bed.getDimensionY());

    }
}
