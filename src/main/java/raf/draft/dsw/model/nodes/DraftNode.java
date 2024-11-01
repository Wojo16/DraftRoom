package raf.draft.dsw.model.nodes;

public abstract class  DraftNode {
    private String Ime;
    private DraftNode parent;

    public DraftNode(String ime) {
        Ime = ime;
    }
    public abstract void display();
}

