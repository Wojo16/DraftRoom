package raf.draft.dsw.controller.actions.save.actions;

import raf.draft.dsw.controller.actions.toolbaractions.AbstractRoomAction;
import raf.draft.dsw.core.ApplicationFramework;
import raf.draft.dsw.gui.swing.tree.model.DraftTreeItem;
import raf.draft.dsw.gui.swing.view.MainFrame;
import raf.draft.dsw.model.structures.Project;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.IOException;

public class SaveAction extends AbstractRoomAction {
    public SaveAction() {
        putValue(ACCELERATOR_KEY, KeyStroke.getKeyStroke(KeyEvent.VK_S, InputEvent.CTRL_DOWN_MASK));
        putValue(SMALL_ICON, loadIcon("/images/save.png"));
        putValue(NAME, "Save");
        putValue(SHORT_DESCRIPTION, "Save");
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        DraftTreeItem selected = MainFrame.getInstance().getDraftTree().getSelectedNode();
        if(selected == null) return;
        Project project = selected.getDraftNode().findParentProject();
        if (project != null) {
            if (!project.getProjectChanged()) return;
            String path = project.getPutanja();
            if(path == null) {
                JFileChooser fileChooser = new JFileChooser();
                fileChooser.setDialogTitle("Choose project directory");
                fileChooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);

                int userSelection = fileChooser.showSaveDialog(null);
                if (userSelection != JFileChooser.APPROVE_OPTION) return;

                try {
                    File dir = fileChooser.getSelectedFile();
                    if(!dir.isDirectory()) dir = dir.getParentFile();
                    path = new File(dir, project.getIme()+ ".json").getCanonicalPath();
                    project.setPutanja(path);
                } catch (IOException ex) {
                    //ApplicationFramework.getInstance().getMessageGenerator().generateError("Error choosing project directory.");
                    return;
                }
            }
            ApplicationFramework.getInstance().getSerializer().saveProject(project);
            project.setProjectChanged(false);
    }
    }
}
