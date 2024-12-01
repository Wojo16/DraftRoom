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
        Project selectedProject = treeItemSelected.getParentProject();
        if(selectedProject != null && selectedProject != MainFrame.getInstance().getTabPaneModel().getProject())
            MainFrame.getInstance().getTabPaneModel().setProject(selectedProject);
        System.out.println("Salekovan cvor:" + treeItemSelected.getDraftNode().getIme());
        System.out.println("getPath:" + e.getPath());
    }

}
