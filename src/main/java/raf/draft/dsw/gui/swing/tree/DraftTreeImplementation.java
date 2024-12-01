package raf.draft.dsw.gui.swing.tree;

import raf.draft.dsw.controller.actions.AbstractRoomAction;
import raf.draft.dsw.controller.actions.NewBuildingAction;
import raf.draft.dsw.controller.actions.NewRoomAction;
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

import javax.swing.*;
import javax.swing.tree.DefaultTreeModel;
import java.awt.*;
import java.awt.desktop.AppForegroundListener;

public class DraftTreeImplementation implements DraftTree{
    private DraftTreeView treeView;
    private DefaultTreeModel treeModel;
    private int brProject = 1;
    private int brBuilding = 1;
    private int brRoom = 1;
    private DraftNode createChild(DraftNode parent){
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
        }
        item.removeFromParent();
        treeView.expandPath(treeView.getSelectionPath());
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
    public DraftNode createNode(DraftNode parent) {
        return null;
    }

}
