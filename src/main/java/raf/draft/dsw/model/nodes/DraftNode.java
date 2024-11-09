package raf.draft.dsw.model.nodes;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import raf.draft.dsw.gui.swing.tree.treeobserver.TreeObserver;

@Getter
@Setter
public abstract class  DraftNode implements TreeObserver {
    private String ime;
    private DraftNode parent;

    public DraftNode(String ime) {
        this.ime = ime;
    }

    public DraftNode(String ime, DraftNode parent) {
        this.ime = ime;
        this.parent = parent;
    }
    public abstract void display();
}

