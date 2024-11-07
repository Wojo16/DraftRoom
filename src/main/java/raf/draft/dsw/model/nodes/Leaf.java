package raf.draft.dsw.model.nodes;

import raf.draft.dsw.gui.swing.tree.treeobserver.TabPublisher;
import raf.draft.dsw.gui.swing.tree.treeobserver.TreeObserver;

public abstract class Leaf extends DraftNode implements TreeObserver {
   TabPublisher tabPublisher;
    public Leaf(String ime) {
        super(ime);
        tabPublisher = new TabPublisher();
    }
}
