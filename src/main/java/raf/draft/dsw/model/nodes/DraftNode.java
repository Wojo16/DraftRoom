package raf.draft.dsw.model.nodes;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
public abstract class  DraftNode {
    private String ime;
    @ToString.Exclude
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

