package raf.draft.dsw.gui.swing.tree;

import raf.draft.dsw.controller.actions.toolbaractions.AbstractRoomAction;
import raf.draft.dsw.controller.actions.toolbaractions.NewBuildingAction;
import raf.draft.dsw.controller.actions.toolbaractions.NewRoomAction;
import raf.draft.dsw.core.ApplicationFramework;
import raf.draft.dsw.gui.swing.tree.model.DraftTreeItem;
import raf.draft.dsw.gui.swing.tree.view.DraftTreeView;
import raf.draft.dsw.gui.swing.view.MainFrame;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.nodes.DraftNodeComposite;
import raf.draft.dsw.model.structures.Building;
import raf.draft.dsw.model.structures.Project;
import raf.draft.dsw.model.structures.ProjectExplorer;
import raf.draft.dsw.model.structures.Room;
import raf.draft.dsw.model.structures.roomelements.RoomElement;

import javax.swing.*;
import javax.swing.tree.DefaultTreeModel;
import javax.swing.tree.TreeNode;
import javax.swing.tree.TreePath;

public class DraftTreeImplementation implements DraftTree{
    private DraftTreeView treeView;
    private DefaultTreeModel treeModel;
    private int brProject = 1;
    private int brBuilding = 1;
    private int brRoom = 1;
    public DraftNode createChild(DraftNode parent){
        String type="";
        String naziv="";
        if(parent == null)return null;
        else if(parent instanceof ProjectExplorer) {
          type="Project";
          naziv = "Project"+brProject++;
        }
        else if (parent instanceof Project) {
            if(AbstractRoomAction.getLastExecutedAction() instanceof NewBuildingAction) {
                type = "Building";
                naziv = "Building"+brBuilding++;
            }
            else if(AbstractRoomAction.getLastExecutedAction() instanceof NewRoomAction){
                naziv = "Room"+brRoom++;
                type="Room";
            }
        } else if(parent instanceof Building) {
            naziv = "Room"+brRoom++;
            type="Room";
        }
        return ApplicationFramework.getInstance().getDraftRoomRepository().createNode(type,naziv,parent);
    }


    @Override
    public DraftTreeView generateTree(ProjectExplorer projectExplorer) {
        DraftTreeItem root = new DraftTreeItem(projectExplorer);
        treeModel = new DefaultTreeModel(root);
        treeView = new DraftTreeView(treeModel);
        return treeView;
    }

    @Override
    public void addChild(DraftTreeItem parent) {
        if(!(parent.getDraftNode()instanceof DraftNodeComposite))
            return;
        DraftNode child = createChild(parent.getDraftNode());
        parent.add(new DraftTreeItem(child));
        ((DraftNodeComposite)parent.getDraftNode()).addChild(child);
        treeView.expandPath(treeView.getSelectionPath());
        SwingUtilities.updateComponentTreeUI(treeView);
        if(child instanceof Room room){
            Project activeProject = MainFrame.getInstance().getTabPaneModel().getProject();
            if((parent.getDraftNode() instanceof Project project && project.equals(activeProject)) || parent.getParentProject().equals(activeProject)){
                MainFrame.getInstance().getTabPaneModel().addTab(room);
            }
        }
    }

    @Override
    public void addChild(DraftTreeItem parent, DraftNode element) {
        addRecursive(parent,element);
        treeView.expandPath(treeView.getSelectionPath());
        SwingUtilities.updateComponentTreeUI(treeView);
    }

    private void addRecursive(DraftTreeItem parent, DraftNode element) {
        if(element instanceof Room room){
            Project activeProject = MainFrame.getInstance().getTabPaneModel().getProject();
            if((parent.getDraftNode() instanceof Project project && project.equals(activeProject)) || parent.getParentProject().equals(activeProject)){
                MainFrame.getInstance().getTabPaneModel().addTab(room);
            }
        }
        DraftTreeItem parent1 = new DraftTreeItem(element);
        parent.add(parent1);
        if(element instanceof DraftNodeComposite){
            for(DraftNode child : ((DraftNodeComposite)element).getChildren()){
                addRecursive(parent1, child);
            }
        }
    }

    @Override
    public void loadProject(Project project) {
        DraftTreeItem rootTreeItem = (DraftTreeItem) treeModel.getRoot();
        DraftTreeItem projectTreeItem = addChildrenRecursive(project, rootTreeItem);
        treeView.expandPath(new TreePath(projectTreeItem.getPath()));
        SwingUtilities.updateComponentTreeUI(treeView);
    }
    private DraftTreeItem addChildrenRecursive(DraftNode node, DraftTreeItem parent){
        DraftTreeItem childTreeItem = new DraftTreeItem(node);
        parent.add(childTreeItem);
        if(node instanceof DraftNodeComposite composite)
            for(DraftNode child : composite.getChildren())
                addChildrenRecursive(child, childTreeItem);
        return childTreeItem;
    }
    @Override
    public void removeChild(DraftTreeItem item) {
        if(item.getDraftNode() instanceof Room room) {
            room.getParent().removeChild(room);
            MainFrame.getInstance().getTabPaneModel().removeTabByRoom(room);
        }
        else if(item.getDraftNode() instanceof Building building) {
            for (DraftNode node : building.getChildren())
                if (node instanceof Room room)
                    MainFrame.getInstance().getTabPaneModel().removeTabByRoom(room);
            building.getParent().removeChild(building);
        }
        else if(item.getDraftNode() instanceof Project project) {
            if (project.equals(MainFrame.getInstance().getTabPaneModel().getProject())) {
                MainFrame.getInstance().getTabPaneModel().setProject(null);
                project.getParent().removeChild(project);
            }
        }else item.getDraftNode().getParent().removeChild(item.getDraftNode());
        item.removeFromParent();
        treeView.expandPath(treeView.getSelectionPath());
        SwingUtilities.updateComponentTreeUI(treeView);
    }
    @Override
    public void loadRoomPattern(Room room) {
        DraftTreeItem roomTreeItem = findTreeItem(room);
        for(DraftNode element : room.getElements()){
            DraftTreeItem childTreeItem = new DraftTreeItem(element);
            roomTreeItem.add(childTreeItem);
        }
        treeView.expandPath(new TreePath(roomTreeItem.getPath()));
        SwingUtilities.updateComponentTreeUI(treeView);
    }
    @Override
    public void renameNode(DraftTreeItem parent) {
    }
    @Override
    public DraftTreeItem getSelectedNode() {
        return (DraftTreeItem) treeView.getLastSelectedPathComponent();
    }

    @Override
    public DraftTreeItem getTreeItem(DraftNode draftNode) {
        // Start the search from the root of the tree
        TreeNode root = (TreeNode) treeModel.getRoot();
        return findTreeItemRecursive(root, draftNode);
    }

    @Override
    public DraftTreeView getTreeView() {
        return this.treeView;
    }
    public DraftTreeItem findTreeItem(DraftNode node) {
        TreeNode root = (TreeNode) treeModel.getRoot();
        return findTreeItemRecursive(root, node);
    }
    private DraftTreeItem findTreeItemRecursive(TreeNode currentNode, DraftNode targetNode) {
        if (currentNode instanceof DraftTreeItem treeItem) {
            if (treeItem.getDraftNode().equals(targetNode)) {
                return treeItem;
            }
        }
        // Iterate over the children and perform the search recursively
        for (int i = 0; i < currentNode.getChildCount(); i++) {
            TreeNode childNode = currentNode.getChildAt(i);
            DraftTreeItem result = findTreeItemRecursive(childNode, targetNode);

            // If a match is found, return it
            if (result != null) {
                return result;
            }
        }
        // Return null if the node is not found in this branch
        return null;
    }
}
