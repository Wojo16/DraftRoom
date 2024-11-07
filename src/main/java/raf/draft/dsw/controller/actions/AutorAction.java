package raf.draft.dsw.controller.actions;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;

public class AutorAction extends AbstractRoomAction{

    public AutorAction() {
        putValue(ACCELERATOR_KEY, KeyStroke.getKeyStroke(
                KeyEvent.VK_N, ActionEvent.CTRL_MASK));
        putValue(SMALL_ICON, loadIcon("/images/writer.png"));
        putValue(NAME, "Autor Action");
        putValue(SHORT_DESCRIPTION, "Autor Action");
    }
    @Override
    public void actionPerformed(ActionEvent e) {

    }
}
