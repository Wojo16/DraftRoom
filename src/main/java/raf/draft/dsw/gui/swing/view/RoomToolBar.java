package raf.draft.dsw.gui.swing.view;

import raf.draft.dsw.controller.actions.ActionManager;

import javax.swing.*;

public class RoomToolBar extends JToolBar {
    public RoomToolBar(ActionManager actionManager) {
        super(VERTICAL);
        setFloatable(false);
        add(actionManager.getAddStateAction());
    }
}
