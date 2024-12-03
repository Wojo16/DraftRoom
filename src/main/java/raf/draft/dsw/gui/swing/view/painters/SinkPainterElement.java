package raf.draft.dsw.gui.swing.view.painters;
import raf.draft.dsw.model.structures.roomelements.RoomElement;
import raf.draft.dsw.model.structures.roomelements.Sink;

import java.awt.*;

public class SinkPainterElement extends PainterElement {
    public SinkPainterElement(RoomElement roomElement) {
        super(roomElement);
    }
    @Override
    public void paint(Graphics g) {
        Sink sink = (Sink)this.roomElement;
    }
}
