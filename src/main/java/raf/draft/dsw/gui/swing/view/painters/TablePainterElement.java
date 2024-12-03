package raf.draft.dsw.gui.swing.view.painters;

import raf.draft.dsw.model.structures.roomelements.RoomElement;
import raf.draft.dsw.model.structures.roomelements.Table;

import java.awt.*;

public class TablePainterElement extends PainterElement {
    public TablePainterElement(RoomElement roomElement) {
        super(roomElement);
    }
    @Override
    public void paint(Graphics g) {
        Table table = (Table)this.roomElement;
    }
}
