package raf.draft.dsw.controller.actions.toolbaractions;

import raf.draft.dsw.core.ApplicationFramework;
import raf.draft.dsw.gui.swing.tree.model.DraftTreeItem;
import raf.draft.dsw.gui.swing.view.MainFrame;
import raf.draft.dsw.model.structures.Project;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;

public class ChangePath extends AbstractRoomAction{

    public ChangePath() {
        putValue(ACCELERATOR_KEY, KeyStroke.getKeyStroke(
                KeyEvent.VK_P, ActionEvent.CTRL_MASK));
        putValue(SMALL_ICON, loadIcon("/images/ChangePathIcon.png"));
        putValue(NAME, "Change Path");
        putValue(SHORT_DESCRIPTION, "Change Path");
    }@Override
    public void actionPerformed(ActionEvent e) {
        DraftTreeItem selected = (DraftTreeItem) MainFrame.getInstance().getDraftTree().getSelectedNode();
        if(selected.getDraftNode() instanceof Project){
            JOptionPane optionPane = new JOptionPane("Unesite Path:");
            JTextField pathField = new JTextField(20);
            JDialog dialog = optionPane.createDialog(null);
            optionPane.add(pathField);
            dialog.setVisible(true);
            String path = pathField.getText();
            ((Project) selected.getDraftNode()).setPutanja(path);
        }else{
            ApplicationFramework.getInstance().getMessageGenerator().generateError("PATH_ONLY_FOR_PROJECT");
        }
    }
}
