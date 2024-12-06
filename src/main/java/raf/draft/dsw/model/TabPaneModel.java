package raf.draft.dsw.model;

import lombok.Getter;
import lombok.Setter;
import raf.draft.dsw.controller.observer.IPublisher;
import raf.draft.dsw.controller.observer.ISubscriber;
import raf.draft.dsw.gui.swing.view.RoomView;
import raf.draft.dsw.model.events.EventModel;
import raf.draft.dsw.model.events.EventType;
import raf.draft.dsw.model.structures.Project;
import raf.draft.dsw.model.structures.Room;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class TabPaneModel implements IPublisher {
    private List<ISubscriber> subscribers;
    private Project project;
    private List<RoomView> openedTabs;
    private RoomView currentTab;


    public TabPaneModel(){
        subscribers = new ArrayList<>();
        openedTabs = new ArrayList<>();
        project = null;
        currentTab = null;
    }

    public void setProject(Project project) {
        this.project = project;
        notifySubscribers(project);
        openedTabs.clear();
        if(project != null)
            for(Room room : project.getAllRooms()){
                RoomView newTab = new RoomView(room);
                openedTabs.add(newTab);
            }
        setActiveTab(null);
        notifySubscribers(new EventModel(EventType.PROJECT_SET, project));
    }

    public void removeTabByRoom(Room room) {
        for(RoomView tab : openedTabs){
            if(!tab.getRoom().equals(room)) continue;
            openedTabs.remove(tab);
            notifySubscribers(new EventModel(EventType.TAB_DELETE, tab));
            break;
        }
    }

    public void addTab(Room room) {
        RoomView newTab = new RoomView(room);
        openedTabs.add(newTab);
        notifySubscribers(new EventModel(EventType.TAB_ADD, newTab));
    }

    public void renameTabByRoom(Room room, String newName) {
        for(RoomView tab : openedTabs){
            if(!tab.getRoom().equals(room)) continue;
            if(tab.getName().equals(newName)) return;
            tab.setName(newName);
            notifySubscribers(new EventModel(EventType.TAB_RENAME, tab));
        }
    }

    public void setActiveTab(RoomView tab) {
        currentTab = tab;
        notifySubscribers(new EventModel(EventType.TAB_SELECTED, currentTab));
    }

    @Override
    public void registerSubscriber(ISubscriber Isubscriber) {
        subscribers.add(Isubscriber);
    }

    @Override
    public void removeSubscriber(ISubscriber Isubscriber) {
        subscribers.remove(Isubscriber);
    }

    @Override
    public void notifySubscribers(Object value) {
        for(ISubscriber subscriber : subscribers) {
            subscriber.update(value);
        }
    }
}
