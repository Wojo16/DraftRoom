package raf.draft.dsw.model.nodes;

import raf.draft.dsw.model.structures.TabPublisher;
import raf.draft.dsw.gui.swing.tree.treeobserver.TreeObserver;

public abstract class Leaf extends DraftNode implements TreeObserver {
   TabPublisher tabPublisher;
    public Leaf(String ime,DraftNode parent) {
        super(ime,parent);
        tabPublisher = new TabPublisher();
    }
}
