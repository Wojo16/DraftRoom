package raf.draft.dsw.controller.actions;

import raf.draft.dsw.core.ApplicationFramework;
import raf.draft.dsw.gui.swing.tree.model.DraftTreeItem;
import raf.draft.dsw.gui.swing.view.MainFrame;
import raf.draft.dsw.model.structures.Building;
import raf.draft.dsw.model.structures.Project;
import raf.draft.dsw.model.structures.ProjectExplorer;
import raf.draft.dsw.model.structures.Room;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;

public class NewRoomAction extends AbstractRoomAction{
    public NewRoomAction() {
        putValue(ACCELERATOR_KEY, KeyStroke.getKeyStroke(
                KeyEvent.VK_E, ActionEvent.CTRL_MASK));
        putValue(SMALL_ICON, loadIcon("/images/addroom.png"));
        putValue(NAME, "New Room");
        putValue(SHORT_DESCRIPTION, "New Room");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        setAsLastExecuted();
        DraftTreeItem selected = (DraftTreeItem) MainFrame.getInstance().getDraftTree().getSelectedNode();
        if(selected == null) {
            ApplicationFramework.getInstance().getMessageGenerator().generateError("SELECTNODE");
            return;
        }
        if(selected.getDraftNode() instanceof ProjectExplorer) {  ApplicationFramework.getInstance().getMessageGenerator().generateError("PROJECTEXPLORER_WRONG_ADD");

            return;}
        if(selected.getDraftNode() instanceof Room) {
            ApplicationFramework.getInstance().getMessageGenerator().generateError("CANTADDROOMINROOM");

            return;
        }
        MainFrame.getInstance().getDraftTree().addChild(selected);
        //ApplicationFramework.getInstance().getTabPublisher().notifyObservers("Selected Node", selected.getDraftNode());
    }
}
