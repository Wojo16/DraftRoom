package raf.draft.dsw.gui.swing.view;

import lombok.Getter;
import lombok.Setter;
import raf.draft.dsw.controller.listeners.TabPaneChangeListener;
import raf.draft.dsw.controller.observer.ISubscriber;
import raf.draft.dsw.model.TabPaneModel;
import raf.draft.dsw.model.messages.Message;
import raf.draft.dsw.model.nodes.DraftNode;

import javax.swing.*;
public class TabPane extends JTabbedPane implements ISubscriber {
    private final TabPaneModel model;

    public TabPane(TabPaneModel model) {
        this.model = model;
        initialize();
    }

    private void initialize() {
        this.model.registerSubscriber(this);
        addChangeListener(new TabPaneChangeListener(this.model));
    }

    public void refresh() {
        removeAll();
        int ind = 0;
        for (Tab tab : model.getOpenedTabs()) {
            add(tab);
            setBackgroundAt(ind++, tab.getcolor());
        }
    }



    @Override
    public void update(String message, DraftNode draftNode) {

    }

    @Override
    public void update(Message message) {

    }

    @Override
    public void update(Object value) {

    }
}