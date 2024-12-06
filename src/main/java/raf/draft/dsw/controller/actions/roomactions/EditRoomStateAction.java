package raf.draft.dsw.controller.actions.roomactions;

import raf.draft.dsw.controller.actions.toolbaractions.AbstractRoomAction;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;

public class EditRoomStateAction extends AbstractRoomAction {
    public EditRoomStateAction() {
        putValue(ACCELERATOR_KEY, KeyStroke.getKeyStroke(KeyEvent.VK_I, ActionEvent.CTRL_MASK));
        putValue(SMALL_ICON, loadIcon("/images/EditRoomIcon.png"));
        putValue(NAME, "Edit Room");
        putValue(SHORT_DESCRIPTION, "Edit Room");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        //...
    }
}
