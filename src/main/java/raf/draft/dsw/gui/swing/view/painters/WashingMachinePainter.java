package raf.draft.dsw.gui.swing.view.painters;

import raf.draft.dsw.model.structures.roomelements.RoomElement;
import raf.draft.dsw.model.structures.roomelements.WashingMachine;

import java.awt.*;

public class WashingMachinePainter extends Painter{
    public WashingMachinePainter(RoomElement roomElement) {
        super(roomElement);
    }

    @Override
    public void paint(Graphics g) {
        WashingMachine washingMachine = (WashingMachine) this.roomElement;
    }

}
