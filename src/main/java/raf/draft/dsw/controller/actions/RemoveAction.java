package raf.draft.dsw.controller.actions;

import com.sun.tools.javac.Main;
import raf.draft.dsw.core.ApplicationFramework;
import raf.draft.dsw.gui.swing.tree.model.DraftTreeItem;
import raf.draft.dsw.gui.swing.view.MainFrame;
import raf.draft.dsw.model.structures.ProjectExplorer;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;

public class RemoveAction extends AbstractRoomAction{

    public RemoveAction() {
        putValue(ACCELERATOR_KEY, KeyStroke.getKeyStroke(
                KeyEvent.VK_D, ActionEvent.CTRL_MASK));
        putValue(SMALL_ICON, loadIcon("/images/delete.png"));
        putValue(NAME, "Remove");
        putValue(SHORT_DESCRIPTION, "Remove");
    }
    @Override
    public void actionPerformed(ActionEvent e) {

        setAsLastExecuted();
        DraftTreeItem selected = (DraftTreeItem) MainFrame.getInstance().getDraftTree().getSelectedNode();
        if((selected.getDraftNode() instanceof ProjectExplorer)){
            ApplicationFramework.getInstance().getMessageGenerator().generateError("NODE_CANNOT_BE_DELETED");
        }
        MainFrame.getInstance().getTabbedPane().removeAll();
        MainFrame.getInstance().getDraftTree().removeChild(selected);
        //ApplicationFramework.getInstance().getTabPublisher().notifyObservers("Selected Node",selected.getDraftNode());


    }
}
