package raf.draft.dsw.gui.swing.view.painters;
import raf.draft.dsw.model.structures.roomelements.Boiler;
import raf.draft.dsw.model.structures.roomelements.RoomElement;

import javax.swing.*;
import java.awt.*;

public class BoilerPainter extends Painter {
    public BoilerPainter(RoomElement roomElement) {
        super(roomElement);
    }
    @Override
    public void paint(Graphics g) {
        Boiler boiler = (Boiler) this.roomElement;
    }
}
