package raf.draft.dsw.gui.swing.tree;

import raf.draft.dsw.gui.swing.tree.model.DraftTreeItem;
import raf.draft.dsw.gui.swing.tree.view.DraftTreeView;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.structures.Project;
import raf.draft.dsw.model.structures.ProjectExplorer;
import raf.draft.dsw.model.structures.Room;
import raf.draft.dsw.model.structures.roomelements.RoomElement;

import java.awt.*;

public interface DraftTree {
    DraftTreeView generateTree(ProjectExplorer projectExplorer);
    void addChild(DraftTreeItem parent);
    void addChild(DraftTreeItem parent, DraftNode element );
    DraftNode createChild(DraftNode parent);
    void removeChild(DraftTreeItem parent);
    void renameNode(DraftTreeItem parent);
    DraftTreeItem getSelectedNode();
    DraftTreeItem getTreeItem(DraftNode draftNode);
    void loadRoomPattern(Room room);
    DraftTreeView getTreeView();

    void loadProject(Project loadedProject);
}
