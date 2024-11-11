package raf.draft.dsw.model.structures;

import org.w3c.dom.Node;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.nodes.DraftNodeComposite;

import java.util.List;

public class ProjectExplorer extends DraftNodeComposite {
    public ProjectExplorer(String ime) {
        super(ime, null);
    }

    @Override
    public void addChild(DraftNode child) {
        if (child != null &&  child instanceof Project){
            Project project = (Project) child;
            if (!this.getChildren().contains(project)){
                this.getChildren().add(project);
            }
        }
    }

    @Override
    public void removeChild(DraftNode child) {
        super.removeChild(child);
    }

    @Override
    public void update(String message, DraftNode draftNode) {

    }
}
