package raf.draft.dsw.model.nodes;

import raf.draft.dsw.controller.observer.treeobserver.TreeObserver;

public abstract class Leaf extends DraftNode implements TreeObserver {
    public Leaf(String ime,DraftNode parent) {
        super(ime,parent);
    }
}
