package raf.draft.dsw.controller.actions;

import raf.draft.dsw.gui.swing.tree.model.DraftTreeItem;
import raf.draft.dsw.gui.swing.view.MainFrame;
import raf.draft.dsw.model.structures.ProjectExplorer;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;

public class NewBuildingAction extends AbstractRoomAction{
    public NewBuildingAction() {
        putValue(ACCELERATOR_KEY, KeyStroke.getKeyStroke(
                KeyEvent.VK_N, ActionEvent.CTRL_MASK));
        putValue(SMALL_ICON, loadIcon("/images/addbuilding1.png"));
        putValue(NAME, "New Building");
        putValue(SHORT_DESCRIPTION, "New Building");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        setAsLastExecuted();

        DraftTreeItem selected = (DraftTreeItem) MainFrame.getInstance().getDraftTree().getSelectedNode();
        if(selected == null) {
            System.out.println("Seletujte Gde Zelite Dodati");
            return;
        }
        if(selected.getDraftNode() instanceof ProjectExplorer) {  MainFrame.getInstance().getMessageGenerator().generateError("PROJECTEXPLORER_WRONG_ADD");

        return;}
        MainFrame.getInstance().getDraftTree().addChild(selected);
    }
}
