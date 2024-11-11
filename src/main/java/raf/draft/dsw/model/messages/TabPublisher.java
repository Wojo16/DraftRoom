package raf.draft.dsw.model.messages;

import lombok.Getter;
import lombok.Setter;
import raf.draft.dsw.controller.observer.treeobserver.TreeObserver;
import raf.draft.dsw.controller.observer.treeobserver.TreePublisher;
import raf.draft.dsw.model.nodes.DraftNode;

import java.util.ArrayList;
import java.util.List;
@Getter
@Setter
public class TabPublisher implements TreePublisher {
    private List<TreeObserver> observers = new ArrayList<>();
    @Override
    public void addObserver(TreeObserver observer) {
        observers.add(observer);
    }

    @Override
    public void removeObserver(TreeObserver observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers(String message,DraftNode draftNode) {
        for (TreeObserver observer : observers) {
            observer.update(message,draftNode);
        }
    }
    public void PathIsChanged(DraftNode draftNode) {
        notifyObservers("Path Changed",draftNode);
    }
    public void NameIsChanged(DraftNode draftNode) {
        notifyObservers("Name Changed",draftNode);

    }
    public void selectedProjectForProjectView(DraftNode draftNode) {
        notifyObservers("Selected Node",draftNode);
    }
    public void selectedBuildingForProjectView(DraftNode draftNode) {
        notifyObservers("Selected Node",draftNode);
    }
    public void selectedRoomForProjectView(DraftNode draftNode){
        notifyObservers("Selected Node", draftNode);
    }
}
