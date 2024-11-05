package raf.draft.dsw.gui.swing.view;

import raf.draft.dsw.controller.actions.AboutUsAction;
import raf.draft.dsw.controller.actions.ActionManager;
import raf.draft.dsw.controller.actions.ExitAction;
import raf.draft.dsw.controller.actions.NewProjectAction;

import javax.swing.*;

public class MyToolBar extends JToolBar {
    public MyToolBar(ActionManager actionManager) {
        super(HORIZONTAL);
        setFloatable(false);

        ExitAction ea = new ExitAction();
        AboutUsAction aba = new AboutUsAction();
        NewProjectAction npa = new NewProjectAction();
        add(actionManager.getNewProjectAction());
        add(actionManager.getNewBuildingAction());
        add(actionManager.getNewRoomAction());
        add(actionManager.getExitAction());
        add(actionManager.getAboutUsAction());
    }
}
