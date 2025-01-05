package raf.draft.dsw.controller.commands.implementation;

import raf.draft.dsw.controller.commands.Command;
import raf.draft.dsw.gui.swing.tree.DraftTree;
import raf.draft.dsw.gui.swing.tree.model.DraftTreeItem;
import raf.draft.dsw.gui.swing.view.MainFrame;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.nodes.DraftNodeComposite;
import raf.draft.dsw.model.structures.roomelements.RoomElement;

import java.util.ArrayList;
import java.util.List;

public class DeleteCommand extends Command {
    private List<DraftNode> children;
    private DraftNodeComposite parent;

    public DeleteCommand(DraftNode child){
        this.children = new ArrayList<DraftNode>();
        this.children.add(child);
        this.parent = (DraftNodeComposite) child.getParent();
    }

    public DeleteCommand(DraftNode child, DraftNodeComposite parent) {
        this.children = new ArrayList<>();
        this.children.add(child);
        this.parent = parent;
    }

    public DeleteCommand(List<RoomElement> children, DraftNodeComposite parent) {
        this.children = new ArrayList<>(children);
        this.parent = parent;
    }

    @Override
    public void doCommand() {
        for(DraftNode child : children){
            DraftTreeItem tmp = MainFrame.getInstance().getDraftTree().getTreeItem(child);
            MainFrame.getInstance().getDraftTree().removeChild(tmp);
            parent.removeChild(child);
        }
    }
    @Override
    public void undoCommand() {
        DraftTreeItem tmp = MainFrame.getInstance().getDraftTree().getTreeItem(parent);
        for(DraftNode child : children){
            MainFrame.getInstance().getDraftTree().addChild(tmp, child);
            parent.addChild(child);
        }
    }
}
