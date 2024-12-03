package raf.draft.dsw.gui.swing.view.painters;

import raf.draft.dsw.model.structures.roomelements.RoomElement;
import raf.draft.dsw.model.structures.roomelements.Wardrobe;

import java.awt.*;

public class WardrobePainterElement extends PainterElement {
    public WardrobePainterElement(RoomElement roomElement) {
        super(roomElement);
    }
    @Override
    public void paint(Graphics g) {
        Wardrobe wardrobe = (Wardrobe) this.roomElement;
    }
}
