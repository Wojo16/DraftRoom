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
        Bed bed = (Bed)this.roomElement;
    }
}
