package raf.draft.dsw.controller.actions;

import raf.draft.dsw.core.ApplicationFramework;
import raf.draft.dsw.gui.swing.tree.model.DraftTreeItem;
import raf.draft.dsw.gui.swing.view.MainFrame;
import raf.draft.dsw.model.structures.ProjectExplorer;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;

public class NameAction extends AbstractRoomAction{
    public NameAction() {
        putValue(ACCELERATOR_KEY, KeyStroke.getKeyStroke(
                KeyEvent.VK_N, ActionEvent.CTRL_MASK));
        putValue(SMALL_ICON, loadIcon("/images/NameChangeIcon.png"));
        putValue(NAME, "Name Change");
        putValue(SHORT_DESCRIPTION, "Name Change");
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        DraftTreeItem selected = (DraftTreeItem) MainFrame.getInstance().getDraftTree().getSelectedNode();
        JOptionPane optionPane = new JOptionPane("Unesite Ime:");
        JTextField nameField = new JTextField(20);
        JDialog dialog = optionPane.createDialog(null);
        optionPane.add(nameField);
        dialog.setVisible(true);
        String newname = nameField.getText();
        selected.setName(newname);
        //ApplicationFramework.getInstance().getTabPublisher().NameIsChanged(selected.getDraftNode());

    }
}
