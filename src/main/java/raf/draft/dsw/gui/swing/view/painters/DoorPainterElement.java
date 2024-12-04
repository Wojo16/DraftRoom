package raf.draft.dsw.gui.swing.view.painters;

import raf.draft.dsw.model.structures.roomelements.Bed;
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
        Graphics2D g2d = (Graphics2D) g;
        g2d.drawArc(door.getLocationX(), door.getLocationY(), door.getDimensionX(), door.getDimensionY(), 0, 180);

    }
}
