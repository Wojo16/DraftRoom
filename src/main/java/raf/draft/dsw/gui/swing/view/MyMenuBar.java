package raf.draft.dsw.gui.swing.view;

import raf.draft.dsw.controller.actions.ActionManager;

import javax.swing.*;
import java.awt.event.KeyEvent;

public class MyMenuBar extends JMenuBar {
    public MyMenuBar(ActionManager actionManager){

        JMenu fileMenu = new JMenu("File");
        JMenu editMenu = new JMenu("Edit");
        fileMenu.setMnemonic(KeyEvent.VK_F);

        editMenu.add(actionManager.getNewProjectAction());
        editMenu.add(actionManager.getNewBuildingAction());
        editMenu.add(actionManager.getNewRoomAction());
        editMenu.addSeparator();
        editMenu.add(actionManager.getRemoveAction());
        editMenu.add(actionManager.getChangePathAction());
        editMenu.add(actionManager.getAutorAction());
        editMenu.add(actionManager.getNameAction());
        fileMenu.add(actionManager.getSaveAction());
        fileMenu.add(actionManager.getSaveAsAction());
        fileMenu.add(actionManager.getSavePatternAction());
        fileMenu.add(actionManager.getOpenAction());
        fileMenu.addSeparator();
        fileMenu.add(actionManager.getAboutUsAction());
        fileMenu.add(actionManager.getExitAction());
        add(fileMenu);
        add(editMenu);
    }
}
