package raf.draft.dsw.gui.swing.view;

import raf.draft.dsw.controller.actions.ActionManager;

import javax.swing.*;

public class RoomToolBar extends JToolBar {
    public RoomToolBar(ActionManager actionManager) {
        super(VERTICAL);
        setFloatable(false);
        add(actionManager.getAddStateAction());
        add(actionManager.getSelectStateAction());
        add(actionManager.getZoomStateAction());
        add(actionManager.getCopyStateAction());
        add(actionManager.getPasteStateAction());
        add(actionManager.getDeleteStateAction());
        add(actionManager.getEditRoomStateAction());
        add(actionManager.getEditStateAction());
        add(actionManager.getMoveStateAction());
        add(actionManager.getResizeStateAction());
        add(actionManager.getRotateLeftStateAction());
        add(actionManager.getRotateRightStateAction());
    }
}
