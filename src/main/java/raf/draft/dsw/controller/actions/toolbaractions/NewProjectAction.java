package raf.draft.dsw.controller.actions.toolbaractions;

import raf.draft.dsw.controller.commands.implementation.AddCommand;
import raf.draft.dsw.core.ApplicationFramework;
import raf.draft.dsw.gui.swing.tree.model.DraftTreeItem;
import raf.draft.dsw.gui.swing.view.MainFrame;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.nodes.DraftNodeComposite;
import raf.draft.dsw.model.structures.Building;
import raf.draft.dsw.model.structures.Project;
import raf.draft.dsw.model.structures.Room;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;

public class NewProjectAction extends AbstractRoomAction {
    public NewProjectAction() {
        putValue(ACCELERATOR_KEY, KeyStroke.getKeyStroke(
                KeyEvent.VK_Q, ActionEvent.CTRL_MASK));
        putValue(SMALL_ICON, loadIcon("/images/NewProjectIcon.png"));
        putValue(NAME, "New Project");
        putValue(SHORT_DESCRIPTION, "New Project");
    }
    public void actionPerformed(ActionEvent e) {

        DraftTreeItem selected = (DraftTreeItem) MainFrame.getInstance().getDraftTree().getSelectedNode();
        if(selected == null) {
            ApplicationFramework.getInstance().getMessageGenerator().generateError("SELECTNODE");
            return;
        }
        if(selected.getDraftNode() instanceof Project) {
            ApplicationFramework.getInstance().getMessageGenerator().generateError("CANTADDPROJECTINPROJECT");
            return;
        }
        if(selected.getDraftNode() instanceof Room) {
            ApplicationFramework.getInstance().getMessageGenerator().generateError("ROOMISLEAF");

            return;
        }
        if(selected.getDraftNode()instanceof Building) {
            ApplicationFramework.getInstance().getMessageGenerator().generateError("BUILDING_WRONG_ADD");
        }
        setAsLastExecuted();
        DraftNode child = MainFrame.getInstance().getDraftTree().createChild(selected.getDraftNode());
        if(child == null) return;
        AddCommand addCommand = new AddCommand((DraftNodeComposite)selected.getDraftNode(),child);
        ApplicationFramework.getInstance().getGui().getCommandManager().addCommand(addCommand);

    }
}
