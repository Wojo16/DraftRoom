package raf.draft.dsw.controller.commands.implementation;

import raf.draft.dsw.controller.commands.Command;
import raf.draft.dsw.gui.swing.tree.model.DraftTreeItem;
import raf.draft.dsw.gui.swing.view.MainFrame;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.nodes.DraftNodeComposite;
import raf.draft.dsw.model.structures.roomelements.RoomElement;

public class AddCommand extends Command {
    private final DraftNodeComposite parent;
    private final DraftNode child;

    public AddCommand(DraftNodeComposite parent, DraftNode child) {
        this.parent = parent;
        this.child = child;
    }

    @Override
    public void doCommand() {
        DraftTreeItem temp1 = MainFrame.getInstance().getDraftTree().getTreeItem(parent);
        MainFrame.getInstance().getDraftTree().addChild(temp1,child);
        parent.addChild(child);
    }

    @Override
    public void undoCommand() {
        DraftTreeItem temp2 = MainFrame.getInstance().getDraftTree().getTreeItem(child);
        MainFrame.getInstance().getDraftTree().removeChild(temp2);
        parent.removeChild(child);
    }
}
