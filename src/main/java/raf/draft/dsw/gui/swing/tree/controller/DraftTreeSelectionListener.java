package raf.draft.dsw.gui.swing.tree.controller;

import com.sun.tools.javac.Main;
import raf.draft.dsw.core.ApplicationFramework;
import raf.draft.dsw.gui.swing.tree.model.DraftTreeItem;
import raf.draft.dsw.gui.swing.view.MainFrame;
import raf.draft.dsw.model.structures.Building;
import raf.draft.dsw.model.structures.Project;
import raf.draft.dsw.model.structures.Room;

import javax.swing.event.TreeSelectionEvent;
import javax.swing.event.TreeSelectionListener;
import javax.swing.tree.TreePath;

public class DraftTreeSelectionListener implements TreeSelectionListener {

    @Override
    public void valueChanged(TreeSelectionEvent e) {
        TreePath path = e.getPath();
        DraftTreeItem treeItemSelected = (DraftTreeItem)path.getLastPathComponent();
        if(treeItemSelected.getDraftNode() instanceof Project){
            //ApplicationFramework.getInstance().getTabPublisher().selectedProjectForProjectView(treeItemSelected.getDraftNode());
        }else if(treeItemSelected.getDraftNode() instanceof Building){

            //ApplicationFramework.getInstance().getTabPublisher().selectedBuildingForProjectView(treeItemSelected.getDraftNode());
        }else if(treeItemSelected.getDraftNode() instanceof Room){

            //ApplicationFramework.getInstance().getTabPublisher().selectedRoomForProjectView(treeItemSelected.getDraftNode());
        }
        System.out.println("Salekovan cvor:" + treeItemSelected.getDraftNode().getIme());
        System.out.println("getPath:" + e.getPath());
    }

}
