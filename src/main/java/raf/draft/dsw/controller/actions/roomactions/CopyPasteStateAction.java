package raf.draft.dsw.controller.actions.roomactions;

import raf.draft.dsw.controller.actions.AbstractRoomAction;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;

public class CopyPasteStateAction extends AbstractRoomAction {
    public CopyPasteStateAction() {
        putValue(ACCELERATOR_KEY, KeyStroke.getKeyStroke(KeyEvent.VK_I, ActionEvent.CTRL_MASK));
        putValue(SMALL_ICON, loadIcon("/images/CopyPasteIcon.png"));
        putValue(NAME, "Copy/Paste");
        putValue(SHORT_DESCRIPTION, "Copy/Paste");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        //...
    }
}
