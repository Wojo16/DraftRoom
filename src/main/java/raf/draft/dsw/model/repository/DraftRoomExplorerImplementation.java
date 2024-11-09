package raf.draft.dsw.model.repository;

import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.nodes.DraftNodeComposite;
import raf.draft.dsw.model.nodes.DraftNodeFactory;
import raf.draft.dsw.model.structures.ProjectExplorer;

public class DraftRoomExplorerImplementation implements DraftRoomRepository{
    private ProjectExplorer projectExplorer;

    public DraftRoomExplorerImplementation() {
        this.projectExplorer = new ProjectExplorer("My project Explorer");
    }

    @Override
    public ProjectExplorer getProjectExplorer() {
        return projectExplorer;
    }

    @Override
    public void addChild(DraftNodeComposite parent, DraftNode child) {
    }

    @Override
    public DraftNode createNode(String type, String name, DraftNode parent) {
        return DraftNodeFactory.getDraftNode(type, name,parent);
    }
}
