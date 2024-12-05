package raf.draft.dsw.controller.actions.toolbaractions;

import raf.draft.dsw.core.ApplicationFramework;
import raf.draft.dsw.gui.swing.tree.model.DraftTreeItem;
import raf.draft.dsw.gui.swing.view.MainFrame;
import raf.draft.dsw.model.structures.Project;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;

public class AutorAction extends AbstractRoomAction{

    public AutorAction() {
        putValue(ACCELERATOR_KEY, KeyStroke.getKeyStroke(
                KeyEvent.VK_A, ActionEvent.ALT_MASK));
        putValue(SMALL_ICON, loadIcon("/images/ChangeAuthorIcon.png"));
        putValue(NAME, "Autor Action");
        putValue(SHORT_DESCRIPTION, "Autor Action");
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        DraftTreeItem selected = (DraftTreeItem) MainFrame.getInstance().getDraftTree().getSelectedNode();
       if(selected.getDraftNode() instanceof Project){
           JOptionPane optionPane = new JOptionPane("Unesite Autora:");
           JTextField autorField = new JTextField(20);
           JDialog dialog = optionPane.createDialog(null);
           optionPane.add(autorField);
           dialog.setVisible(true);
           String autor = autorField.getText();
           ((Project) selected.getDraftNode()).setAutor(autor);
       }else{
           ApplicationFramework.getInstance().getMessageGenerator().generateError("AUTOR_ONLY_FOR_PROJECT");
       }
    }
}
