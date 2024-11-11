package raf.draft.dsw.controller.observer.treeobserver;

import raf.draft.dsw.model.nodes.DraftNode;

public interface TreeObserver {
    void update(String message, DraftNode  draftNode);
}
