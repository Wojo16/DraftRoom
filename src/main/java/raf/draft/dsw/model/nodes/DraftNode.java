package raf.draft.dsw.model.nodes;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public abstract class  DraftNode{
    private String ime;
    private DraftNode parent;

    public DraftNode(String ime) {
        this.ime = ime;
    }
    public abstract void addChild(DraftNode child);
    public abstract void removeChild(DraftNode child);
    public DraftNode(String ime, DraftNode parent) {
        this.ime = ime;
        this.parent = parent;
    }
    public abstract void display();
}

