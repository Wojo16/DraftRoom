package raf.draft.dsw.model.structures;

import org.w3c.dom.Node;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.nodes.DraftNodeComposite;

import java.util.List;

public class Project extends DraftNodeComposite {
    private String ime;
    private String autor;
    private String putanja;

    public Project(String ime, List<DraftNode> children) {
        super(ime, children);
    }

    public String getIme() {
        return ime;
    }

    public void setIme(String ime) {
        this.ime = ime;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getPutanja() {
        return putanja;
    }

    public void setPutanja(String putanja) {
        this.putanja = putanja;
    }

    @Override
    public void addChild(DraftNode child) {
        super.addChild(child);
    }

    @Override
    public void removeChild(DraftNode child) {
        super.removeChild(child);
    }

    @Override
    public void display() {
        super.display();
    }
}
