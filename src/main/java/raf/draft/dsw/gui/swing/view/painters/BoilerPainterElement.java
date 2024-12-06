package raf.draft.dsw.gui.swing.view.painters;
import raf.draft.dsw.model.structures.roomelements.Boiler;
import raf.draft.dsw.model.structures.roomelements.RoomElement;

import java.awt.*;

public class BoilerPainterElement extends PainterElement {
    public BoilerPainterElement(RoomElement roomElement) {
        super(roomElement);
    }
    @Override
    public void paint(Graphics g) {
        Boiler boiler = (Boiler) this.roomElement;
    }
}
