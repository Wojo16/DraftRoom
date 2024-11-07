package raf.draft.dsw.controller.actions;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;

public class NameAction extends AbstractRoomAction{
    public NameAction() {
        putValue(ACCELERATOR_KEY, KeyStroke.getKeyStroke(
                KeyEvent.VK_N, ActionEvent.CTRL_MASK));
        putValue(SMALL_ICON, loadIcon("/images/name.png"));
        putValue(NAME, "Name Action");
        putValue(SHORT_DESCRIPTION, "Name Action");
    }
    @Override
    public void actionPerformed(ActionEvent e) {

    }
}
