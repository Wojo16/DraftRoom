package raf.draft.dsw.model.nodes;

public abstract class Leaf extends DraftNode{
    public Leaf(String ime,DraftNode parent) {
        super(ime,parent);
    }

    public abstract void update(String message, DraftNode node);
}
