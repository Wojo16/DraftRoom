package raf.draft.dsw.controller.actions;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;

public class ChangePath extends AbstractRoomAction{

    public ChangePath() {
        putValue(ACCELERATOR_KEY, KeyStroke.getKeyStroke(
                KeyEvent.VK_N, ActionEvent.CTRL_MASK));
        putValue(SMALL_ICON, loadIcon("/images/path.png"));
        putValue(NAME, "Change Path");
        putValue(SHORT_DESCRIPTION, "Change Path");
    }@Override
    public void actionPerformed(ActionEvent e) {

    }
}
