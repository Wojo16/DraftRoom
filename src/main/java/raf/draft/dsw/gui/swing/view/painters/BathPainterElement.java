package raf.draft.dsw.gui.swing.view.painters;

import raf.draft.dsw.model.structures.roomelements.Bath;
import raf.draft.dsw.model.structures.roomelements.RoomElement;

import java.awt.*;

public class BathPainterElement extends PainterElement {
    public BathPainterElement(RoomElement roomElement) {
        super(roomElement);
    }
    @Override
    public void paint(Graphics g) {
        Bath bath = (Bath)this.roomElement;
    }
}
