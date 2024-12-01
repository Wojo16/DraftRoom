package raf.draft.dsw.model.nodes;

public abstract class Leaf extends DraftNode{
    public Leaf(String ime,DraftNode parent) {
        super(ime,parent);
    }
    @Override
    public void addChild(DraftNode node) {
        throw new UnsupportedOperationException("Leaf node cannot have children");
    }

    @Override
    public void removeChild(DraftNode node) {
        throw new UnsupportedOperationException("Leaf node cannot have children");
    }
}
