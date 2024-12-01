package raf.draft.dsw.gui.swing.tree.model;

import lombok.Getter;
import lombok.Setter;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.structures.Building;
import raf.draft.dsw.model.structures.Project;
import raf.draft.dsw.model.structures.Room;

import javax.swing.tree.DefaultMutableTreeNode;
@Getter
@Setter
public class DraftTreeItem extends DefaultMutableTreeNode {
    private DraftNode draftNode;
    public DraftTreeItem(DraftNode draftNode) {
        this.draftNode = draftNode;
    }

    @Override
    public String toString() {return draftNode.getIme();
    }
    public void setName(String ime){
        this.draftNode.setIme(ime);
    }
    public Project getParentProject() {
        Project parentProject = null;
        if(this.draftNode instanceof Project project)
            parentProject = project;
        else if(this.draftNode instanceof Building building && building.getParent() instanceof Project project){
            parentProject = project;
        }
        else if(this.draftNode instanceof Room room){
            if(room.getParent() instanceof Project project)
                parentProject = project;
            if(room.getParent() instanceof Building building && building.getParent() instanceof Project project)
                parentProject = project;
        }
        return parentProject;
    }
}
