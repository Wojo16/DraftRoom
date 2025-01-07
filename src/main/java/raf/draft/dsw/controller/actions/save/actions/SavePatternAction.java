package raf.draft.dsw.controller.actions.save.actions;

import raf.draft.dsw.controller.actions.toolbaractions.AbstractRoomAction;
import raf.draft.dsw.core.ApplicationFramework;
import raf.draft.dsw.gui.swing.tree.model.DraftTreeItem;
import raf.draft.dsw.gui.swing.view.MainFrame;
import raf.draft.dsw.model.structures.Room;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;
import java.io.File;
import java.net.URL;

public class SavePatternAction extends AbstractRoomAction {
    public SavePatternAction() {
        putValue(ACCELERATOR_KEY, KeyStroke.getKeyStroke(KeyEvent.VK_S, InputEvent.CTRL_DOWN_MASK));
        putValue(SMALL_ICON, loadIcon("/images/savePattern.png"));
        putValue(NAME, "Save Pattern");
        putValue(SHORT_DESCRIPTION, "Save Pattern");
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        DraftTreeItem selected = MainFrame.getInstance().getDraftTree().getSelectedNode();

        if(selected == null) {

            return;}
        if (selected.getDraftNode() instanceof Room room) {
            URL templatesUrl = getClass().getClassLoader().getResource("/templates/");
            File dir = null;
            if (templatesUrl == null) {
                URL resourceUrl = getClass().getClassLoader().getResource("");
                if(resourceUrl == null) {return;}
                File redir = new File(resourceUrl.getFile());
                dir = new File(redir, "templates/");
            }else{
                dir = new File(templatesUrl.getFile());
            }
            if (!dir.exists()&&!dir.mkdirs()) {
                ApplicationFramework.getInstance().getMessageGenerator().generateError("Template directory is missing or inaccessible!");
                return;
            }
            String fileName = JOptionPane.showInputDialog("Enter template name:");
            if (fileName == null || fileName.isEmpty()) return;

            File templateFile = new File(dir, fileName + ".json");
            ApplicationFramework.getInstance().getSerializer().savePattern(room, templateFile.getPath());
    }else   ApplicationFramework.getInstance().getMessageGenerator().generateError("select node");
    }
}
