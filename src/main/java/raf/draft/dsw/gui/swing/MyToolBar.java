package raf.draft.dsw.gui.swing;

import raf.draft.dsw.controller.AboutUsAction;
import raf.draft.dsw.controller.ActionManager;
import raf.draft.dsw.controller.ExitAction;

import javax.swing.*;

public class MyToolBar extends JToolBar {
    public MyToolBar(ActionManager actionManager) {
        super(HORIZONTAL);
        setFloatable(false);

        ExitAction ea = new ExitAction();
        AboutUsAction aba = new AboutUsAction();
        add(actionManager.getExitAction());
        add(actionManager.getAboutUsAction());
    }
}
