package raf.draft.dsw.controller.state.concrete;

import raf.draft.dsw.controller.commands.implementation.AddCommand;
import raf.draft.dsw.controller.state.State;
import raf.draft.dsw.core.ApplicationFramework;
import raf.draft.dsw.gui.swing.tree.model.DraftTreeItem;
import raf.draft.dsw.gui.swing.view.MainFrame;
import raf.draft.dsw.gui.swing.view.RoomView;
import raf.draft.dsw.gui.swing.view.painters.BedPainterElement;
import raf.draft.dsw.gui.swing.view.painters.PainterElement;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.structures.Room;
import raf.draft.dsw.model.structures.roomelements.Bath;
import raf.draft.dsw.model.structures.roomelements.Bed;
import raf.draft.dsw.model.structures.roomelements.ElementFactory;
import raf.draft.dsw.model.structures.roomelements.RoomElement;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;

public class AddState implements State {
    private RoomElement element;
    @Override
    public void onMouseClick(Point p, RoomView roomView) {

        JComboBox<String> comboBox = new JComboBox<>(new String[]{"Bed","Door" ,"Bath", "Boiler","Sink","Table","Toilet","Wardrobe","Washing Machine"});
        JPanel jpane = new JPanel(new BorderLayout());
        jpane.add(comboBox);int result = JOptionPane.showConfirmDialog(null,jpane, "Element", JOptionPane.OK_CANCEL_OPTION, JOptionPane.QUESTION_MESSAGE);
        Room room = roomView.getRoom();
        DraftTreeItem roomTreeItem = MainFrame.getInstance().getDraftTree().getTreeItem(room);
        element = ElementFactory.getRoomElement(comboBox.getSelectedItem().toString(),room);
        element.setLocationX(p.x);
        element.setLocationY(p.y);
        String widths = JOptionPane.showInputDialog("Unesite sirinu elementa");
        String heights = JOptionPane.showInputDialog("Unesite visinu elementa");
        try {
            int height = Integer.parseInt(heights);
            int width = Integer.parseInt(widths);
            element.setDimensionX(width);
            element.setDimensionY(height);
            if(!isElementInsideRoom(element,room)){
                ApplicationFramework.getInstance().getMessageGenerator().generateError("Elementnotinroom");
                return;
            }
            for(DraftNode dn :room.getChildren()){
                RoomElement elementi = (RoomElement) dn;
                if(elementsOverlap(element,elementi)){
                    ApplicationFramework.getInstance().getMessageGenerator().generateError("Elementonelement");
                    return;
                }
            }
            AddCommand addCommand = new AddCommand(room,element);
            ApplicationFramework.getInstance().getGui().getCommandManager().addCommand(addCommand);
            MainFrame.getInstance().getDraftTree().addChild(roomTreeItem, element);
        }catch (NumberFormatException ex) {
            ApplicationFramework.getInstance().getMessageGenerator().generateError("addstategreska");
        }

        room.notifySubscribers(null);

    }
    private boolean elementsOverlap(RoomElement e1, RoomElement e2) {
        return !(e1.getLocationX() + e1.getDimensionX() <= e2.getLocationX() ||
                e2.getLocationX() + e2.getDimensionX() <= e1.getLocationX() ||
                e1.getLocationY() + e1.getDimensionY() <= e2.getLocationY() ||
                e2.getLocationY() + e2.getDimensionY() <= e1.getLocationY());
    }private boolean isElementInsideRoom(RoomElement element, Room room) {
        return element.getLocationXinCm() >= room.getLocX() &&
                element.getLocationYinCm() >= room.getLocY() &&
                element.getLocationXinCm() + element.getDimensionXinCm() <= room.getLocX() + room.getDimX() &&
                element.getLocationYinCm() + element.getDimensionYinCm() <= room.getLocY() + room.getDimY();
    }

    @Override
    public void handleMouseWheel(RoomView roomView, double location) {

    }

    @Override
    public void handleMouseDrag(RoomView roomView, Point point) {

    }

    @Override
    public void mousePressed(RoomView roomView,Point p) {

    }

    @Override
    public void mouseReleased(RoomView roomView, Point p) {

    }


}
