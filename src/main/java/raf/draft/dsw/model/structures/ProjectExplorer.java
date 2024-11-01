package raf.draft.dsw.model.structures;

import org.w3c.dom.Node;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.nodes.DraftNodeComposite;

import java.util.List;

public class ProjectExplorer extends DraftNodeComposite {
    public ProjectExplorer(String ime, List<DraftNode> children) {
        super(ime, children);
    }

    @Override
    public void addChild(DraftNode child) {
        super.addChild(child);
    }

    @Override
    public void removeChild(DraftNode child) {
        super.removeChild(child);
    }
}
