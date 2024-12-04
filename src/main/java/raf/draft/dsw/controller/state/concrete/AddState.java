package raf.draft.dsw.controller.state.concrete;

import raf.draft.dsw.controller.state.State;
import raf.draft.dsw.core.ApplicationFramework;
import raf.draft.dsw.gui.swing.view.RoomView;
import raf.draft.dsw.gui.swing.view.painters.BedPainterElement;
import raf.draft.dsw.gui.swing.view.painters.PainterElement;
import raf.draft.dsw.model.structures.roomelements.Bed;
import raf.draft.dsw.model.structures.roomelements.RoomElement;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;

public class AddState implements State {
    private RoomElement element;
    private String ime;
    @Override
    public void onMouseClick(MouseEvent e, RoomView roomView) {

        Point p = e.getPoint();
        Bed bed = new Bed("oce",roomView.getRoom());
        System.out.println("dosloooo");
        bed.setLocationX(p.x);
        bed.setLocationY(p.y);
        String widths = JOptionPane.showInputDialog("Unesite sirinu elementa");
        String heights = JOptionPane.showInputDialog("Unesite visinu elementa");
        try {
            int height = Integer.parseInt(heights);
            int width = Integer.parseInt(widths);
            bed.setDimensionX(width);
            bed.setDimensionY(height);
        }catch (NumberFormatException ex) {
            ApplicationFramework.getInstance().getMessageGenerator().generateError("Err");
        }

        BedPainterElement bp = new BedPainterElement(bed);
        roomView.getPainterList().add(bp);
        roomView.repaint();

    }
}
