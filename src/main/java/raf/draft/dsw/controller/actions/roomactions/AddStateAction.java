package raf.draft.dsw.controller.actions.roomactions;

import raf.draft.dsw.controller.actions.AbstractRoomAction;
import raf.draft.dsw.controller.listeners.RoomListener;
import raf.draft.dsw.gui.swing.tree.model.DraftTreeItem;
import raf.draft.dsw.gui.swing.view.MainFrame;

import javax.swing.*;
import java.awt.*;
import java.awt.dnd.DragGestureEvent;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;

public class AddStateAction extends AbstractRoomAction {
    public AddStateAction() {
        putValue(ACCELERATOR_KEY, KeyStroke.getKeyStroke(KeyEvent.VK_I, ActionEvent.CTRL_MASK));
        putValue(SMALL_ICON, loadIcon("/images/group.png"));
        putValue(NAME, "Add Element");
        putValue(SHORT_DESCRIPTION, "Add Element");
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        JComboBox<String> comboBox = new JComboBox<>(new String[]{"Bad", "Bath", "Boiler","Sink","Table","Toilet","Wardrobe","Washing Machine"});
        JPanel jpane = new JPanel(new BorderLayout());
        jpane.add(comboBox);
        int result = JOptionPane.showConfirmDialog(null,jpane, "Element", JOptionPane.OK_CANCEL_OPTION, JOptionPane.QUESTION_MESSAGE);

        System.out.println(cElement);
    }
}
