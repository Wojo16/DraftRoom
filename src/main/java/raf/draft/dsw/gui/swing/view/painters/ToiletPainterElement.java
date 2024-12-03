package raf.draft.dsw.gui.swing.view.painters;

import raf.draft.dsw.model.structures.roomelements.RoomElement;
import raf.draft.dsw.model.structures.roomelements.Toilet;

import java.awt.*;

public class ToiletPainterElement extends PainterElement {
    public ToiletPainterElement(RoomElement roomElement) {
        super(roomElement);
    }
    @Override
    public void paint(Graphics g) {
        Toilet toilet = (Toilet)this.roomElement;
    }
}
