package raf.draft.dsw.gui.swing.view;

import raf.draft.dsw.controller.actions.ActionManager;

import javax.swing.*;
import java.awt.event.KeyEvent;

public class MyMenuBar extends JMenuBar {
    public MyMenuBar(ActionManager actionManager){

        JMenu fileMenu = new JMenu("File");
        fileMenu.setMnemonic(KeyEvent.VK_F);
        fileMenu.add(actionManager.getNewProjectAction());
        fileMenu.add(actionManager.getNewBuildingAction());
        fileMenu.add(actionManager.getNewRoomAction());
        fileMenu.add(actionManager.getRemoveAction());
        fileMenu.add(actionManager.getChangePathAction());
        fileMenu.add(actionManager.getAutorAction());
        fileMenu.add(actionManager.getNameAction());
        fileMenu.add(actionManager.getAboutUsAction());
        fileMenu.add(actionManager.getExitAction());

        add(fileMenu);
    }
}
