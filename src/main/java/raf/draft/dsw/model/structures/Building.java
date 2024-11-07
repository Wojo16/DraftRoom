package raf.draft.dsw.model.structures;

import lombok.Getter;
import lombok.Setter;
import org.w3c.dom.Node;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.nodes.DraftNodeComposite;

import java.util.List;
@Getter
@Setter
public class Building extends DraftNodeComposite {
    private String ime;
    private String putanja;

    public Building(String ime, DraftNode parent) {
        super(ime, parent);
        this.ime = ime;
    }

    public Building(String ime, DraftNode parent, List<DraftNode> children) {
        super(ime, parent, children);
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
