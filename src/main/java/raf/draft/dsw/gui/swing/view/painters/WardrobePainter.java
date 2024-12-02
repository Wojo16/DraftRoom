package raf.draft.dsw.gui.swing.view.painters;

import raf.draft.dsw.model.structures.roomelements.RoomElement;
import raf.draft.dsw.model.structures.roomelements.Wardrobe;

import java.awt.*;

public class WardrobePainter extends Painter{
    public WardrobePainter(RoomElement roomElement) {
        super(roomElement);
    }
    @Override
    public void paint(Graphics g) {
        Wardrobe wardrobe = (Wardrobe) this.roomElement;
    }
}
