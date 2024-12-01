package raf.draft.dsw.gui.swing.view;

import lombok.Getter;
import lombok.Setter;
import raf.draft.dsw.controller.listeners.TabPaneChangeListener;
import raf.draft.dsw.controller.observer.ISubscriber;
import raf.draft.dsw.model.TabPaneModel;
import raf.draft.dsw.model.events.EventModel;
import raf.draft.dsw.model.events.EventType;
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
    public void update(Object value) {
        if(value instanceof EventModel event) {
            if (event.getType() == EventType.PROJECT_SET)
                refresh();
            if(event.getType() == EventType.TAB_ADD){
                Tab component = (Tab) event.getValue();
                add(component);
                int index = indexOfComponent(component);
                setBackgroundAt(index, component.getcolor());
            }
            if(event.getType() == EventType.TAB_RENAME){
                JComponent component = (JComponent) event.getValue();
                component.revalidate();
                component.repaint();
                int index = indexOfComponent(component);
                setTitleAt(index, component.getName());
            }
            if(event.getType() == EventType.TAB_DELETE){
                JComponent component = (JComponent) event.getValue();
                remove(component);
            }
        }
    }
}