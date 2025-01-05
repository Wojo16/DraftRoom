package raf.draft.dsw.controller.listeners;

import raf.draft.dsw.core.ApplicationFramework;
import raf.draft.dsw.gui.swing.view.MainFrame;
import raf.draft.dsw.gui.swing.view.RoomView;
import raf.draft.dsw.model.TabPaneModel;
import raf.draft.dsw.model.structures.Room;

import javax.swing.*;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import java.io.File;
import java.net.URL;

public class TabPaneChangeListener implements ChangeListener {
    TabPaneModel tabPaneModel;
    public TabPaneChangeListener(TabPaneModel tabPaneModel) {
        this.tabPaneModel = tabPaneModel;
    }
    @Override
    public void stateChanged(ChangeEvent e) {
        int selectedIndex = MainFrame.getInstance().getTabPane().getSelectedIndex();
        if(selectedIndex == -1) return;
        RoomView tab = MainFrame.getInstance().getTabPaneModel().getOpenedTabs().get(selectedIndex);
        tab.refreshlist();
        tabPaneModel.setActiveTab(tab);
        if(!tab.getRoom().isInitialized() )
            loadPattern(tab.getRoom());
    }
    private void loadPattern(Room room){
        room.initialize();
        int response = JOptionPane.showConfirmDialog(null, "Da li zelite da ucitate sobu iz sablona?", "Ucitaj sablon", JOptionPane.YES_NO_OPTION);
        if (response != JOptionPane.YES_OPTION) return;
        URL  dirURL  = getClass().getClassLoader().getResource("templates");
        if(dirURL == null) {
            ApplicationFramework.getInstance().getMessageGenerator().generateError("Nema sacuvanih templejta");
            return;
        }
        File dir = new File(dirURL.getFile());
        JFileChooser fileChooser = new JFileChooser(dir);
        fileChooser.setFileSelectionMode(JFileChooser.FILES_ONLY);
        int result = fileChooser.showOpenDialog(null);
        if (result != JFileChooser.APPROVE_OPTION) return;
        File selectedFile = fileChooser.getSelectedFile();
        room.loadTemplate(selectedFile);
        MainFrame.getInstance().getDraftTree().loadRoomPattern(room);

    }
}
