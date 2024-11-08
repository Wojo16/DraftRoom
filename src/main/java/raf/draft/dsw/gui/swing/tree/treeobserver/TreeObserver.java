package raf.draft.dsw.gui.swing.tree.treeobserver;

import raf.draft.dsw.model.nodes.DraftNode;

public interface TreeObserver {
    void update(String message, DraftNode  draftNode);
}
