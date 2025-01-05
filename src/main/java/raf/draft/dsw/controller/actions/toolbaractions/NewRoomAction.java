package raf.draft.dsw.controller.actions.toolbaractions;

import raf.draft.dsw.controller.commands.implementation.AddCommand;
import raf.draft.dsw.core.ApplicationFramework;
import raf.draft.dsw.gui.swing.tree.model.DraftTreeItem;
import raf.draft.dsw.gui.swing.view.MainFrame;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.nodes.DraftNodeComposite;
import raf.draft.dsw.model.structures.ProjectExplorer;
import raf.draft.dsw.model.structures.Room;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;

public class NewRoomAction extends AbstractRoomAction{
    public NewRoomAction() {
        putValue(ACCELERATOR_KEY, KeyStroke.getKeyStroke(
                KeyEvent.VK_E, ActionEvent.CTRL_MASK));
        putValue(SMALL_ICON, loadIcon("/images/NewRoomIcon.png"));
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
        DraftNode child = MainFrame.getInstance().getDraftTree().createChild(selected.getDraftNode());
        if(child == null) return;
        AddCommand addCommand = new AddCommand((DraftNodeComposite)selected.getDraftNode(),child);
        ApplicationFramework.getInstance().getGui().getCommandManager().addCommand(addCommand);
    }
}
