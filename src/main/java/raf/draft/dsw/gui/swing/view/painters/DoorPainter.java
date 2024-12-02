package raf.draft.dsw.gui.swing.view.painters;

import raf.draft.dsw.model.structures.roomelements.Door;
import raf.draft.dsw.model.structures.roomelements.RoomElement;

import javax.swing.*;
import java.awt.*;

public class DoorPainter extends Painter{
    public DoorPainter(RoomElement roomElement) {
        super(roomElement);
    }
    @Override
    public void paint(Graphics g) {
        Door door = (Door)this.roomElement;
    }
}
