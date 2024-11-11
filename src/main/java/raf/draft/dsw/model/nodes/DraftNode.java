package raf.draft.dsw.model.nodes;

import lombok.Getter;
import lombok.Setter;
import raf.draft.dsw.controller.observer.treeobserver.TreeObserver;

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

