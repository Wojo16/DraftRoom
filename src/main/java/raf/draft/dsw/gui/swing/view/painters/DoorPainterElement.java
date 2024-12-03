package raf.draft.dsw.gui.swing.view.painters;

import raf.draft.dsw.model.structures.roomelements.Door;
import raf.draft.dsw.model.structures.roomelements.RoomElement;

import java.awt.*;

public class DoorPainterElement extends PainterElement {
    public DoorPainterElement(RoomElement roomElement) {
        super(roomElement);
    }
    @Override
    public void paint(Graphics g) {
        Door door = (Door)this.roomElement;
    }
}
