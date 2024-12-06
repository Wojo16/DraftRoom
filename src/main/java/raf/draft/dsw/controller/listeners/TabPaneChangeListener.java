package raf.draft.dsw.controller.listeners;

import raf.draft.dsw.gui.swing.view.MainFrame;
import raf.draft.dsw.gui.swing.view.RoomView;
import raf.draft.dsw.model.TabPaneModel;

import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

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
        tabPaneModel.setActiveTab(tab);
    }
}
