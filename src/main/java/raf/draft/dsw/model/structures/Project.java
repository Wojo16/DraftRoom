package raf.draft.dsw.model.structures;

import lombok.Getter;
import lombok.Setter;
import raf.draft.dsw.controller.observer.IPublisher;
import raf.draft.dsw.controller.observer.ISubscriber;
import raf.draft.dsw.core.ApplicationFramework;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.nodes.DraftNodeComposite;

import java.util.ArrayList;
import java.util.List;
@Getter
@Setter
public class Project extends DraftNodeComposite implements IPublisher {
    private String ime;
    //ApplicationFramework.getInstance().getTabPublisher().notifyObservers("Autor Change", this);
    @Setter
    private String autor;
    private String putanja;
    private List<ISubscriber> subscribers;

    public Project(String ime, DraftNode parent) {
        super(ime, parent);
        this.ime = ime;
        this.autor = "/";
        this.putanja = "/";
        //ApplicationFramework.getInstance().getTabPublisher().addObserver(this);
    }

    public Project(String ime, DraftNode parent, List<DraftNode> children) {
        super(ime, parent, children);
    }

    public ArrayList<Room> getAllRooms() {
        ArrayList<Room> rooms = new ArrayList<>();
        for (DraftNode node : getChildren()) {
            if(node instanceof Building building) {
                for (DraftNode buildingNode : building.getChildren())
                    if (buildingNode instanceof Room room)
                        rooms.add(room);
            }
            if(node instanceof Room room)
                rooms.add(room);
        }
        return rooms;
    }



    @Override
    public void addChild(DraftNode child) {
        if (child instanceof Building){
            Building building = (Building) child;
            if (!this.getChildren().contains(building)){
                this.getChildren().add(building);
            }
        }else if(child instanceof Room){
            Room room = (Room) child;
            if (!this.getChildren().contains(room)){
                this.getChildren().add(room);
            }
        }
    }

    @Override
    public void removeChild(DraftNode child) {
        super.removeChild(child);
    }

    @Override
    public void display() {
        super.display();
    }

    @Override
    public void update(String message, DraftNode draftNode) {

    }

    @Override
    public void registerSubscriber(ISubscriber Isubscriber) {

    }

    @Override
    public void removeSubscriber(ISubscriber Isubscriber) {

    }

    @Override
    public void notifySubscribers(Object value) {
        for (ISubscriber subscriber : subscribers) {
            subscriber.update(value);
        }
    }
}
