package raf.draft.dsw.controller.actions.toolbaractions;

import raf.draft.dsw.controller.commands.implementation.AddCommand;
import raf.draft.dsw.core.ApplicationFramework;
import raf.draft.dsw.gui.swing.tree.model.DraftTreeItem;
import raf.draft.dsw.gui.swing.view.MainFrame;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.nodes.DraftNodeComposite;
import raf.draft.dsw.model.structures.Building;
import raf.draft.dsw.model.structures.ProjectExplorer;
import raf.draft.dsw.model.structures.Room;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;

public class NewBuildingAction extends AbstractRoomAction{
    public NewBuildingAction() {
        putValue(ACCELERATOR_KEY, KeyStroke.getKeyStroke(
                KeyEvent.VK_W, ActionEvent.CTRL_MASK));
        putValue(SMALL_ICON, loadIcon("/images/NewBuildingIcon.png"));
        putValue(NAME, "New Building");
        putValue(SHORT_DESCRIPTION, "New Building");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        setAsLastExecuted();

        DraftTreeItem selected = (DraftTreeItem) MainFrame.getInstance().getDraftTree().getSelectedNode();
        if(selected == null) {
            ApplicationFramework.getInstance().getMessageGenerator().generateError("SELECTNODE");
            return;
        }
        if(selected.getDraftNode() instanceof Building) {
            ApplicationFramework.getInstance().getMessageGenerator().generateError("CANTADDBUILDINGINBUILDING");

            return;
        }
        if(selected.getDraftNode() instanceof Room) {
            ApplicationFramework.getInstance().getMessageGenerator().generateError("ROOMISLEAF");

            return;
        }
        if(selected.getDraftNode() instanceof ProjectExplorer) {
            ApplicationFramework.getInstance().getMessageGenerator().generateError("PROJECTEXPLORER_WRONG_ADD");
            return;}
        DraftNode child = MainFrame.getInstance().getDraftTree().createChild(selected.getDraftNode());
        if(child == null) return;
        AddCommand addCommand = new AddCommand((DraftNodeComposite)selected.getDraftNode(),child);
        ApplicationFramework.getInstance().getGui().getCommandManager().addCommand(addCommand);
    }
}
