package raf.draft.dsw.gui.swing.view;

import raf.draft.dsw.controller.actions.ActionManager;

import javax.swing.*;

public class MyToolBar extends JToolBar {
    public MyToolBar(ActionManager actionManager) {
        super(HORIZONTAL);
        setFloatable(false);

        add(actionManager.getNewProjectAction());
        add(actionManager.getNewBuildingAction());
        add(actionManager.getNewRoomAction());
        add(actionManager.getRemoveAction());
        add(actionManager.getChangePathAction());
        add(actionManager.getAutorAction());
        add(actionManager.getNameAction());
        add(actionManager.getUndoAction());
        add(actionManager.getDoAction());
        add(actionManager.getAboutUsAction());
        add(actionManager.getExitAction());
    }
}
