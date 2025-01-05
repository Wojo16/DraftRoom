package raf.draft.dsw.model.structures;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Getter;
import lombok.Setter;
import raf.draft.dsw.controller.observer.IPublisher;
import raf.draft.dsw.controller.observer.ISubscriber;
import raf.draft.dsw.core.ApplicationFramework;
import raf.draft.dsw.model.events.EventModel;
import raf.draft.dsw.model.events.EventType;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.nodes.DraftNodeComposite;

import java.util.ArrayList;
import java.util.List;
@Getter
@Setter
public class Project extends DraftNodeComposite implements IPublisher {
    private String ime;
    private String autor;
    private String putanja;
    @JsonIgnore Boolean projectChanged;
    @JsonIgnore private final List<ISubscriber> subscribers = new ArrayList<>();
    public Project() {
        super(null, null);
        this.autor = null;
        this.putanja = null;
        this.projectChanged = true;
    }
    public Project(String ime, DraftNode parent) {
        super(ime, parent);
        this.ime = ime;
        this.autor = "/";
        this.putanja = "/";
        this.projectChanged = true;
    }
    public void appliedChange(){
        this.projectChanged = true;
    }
    public void setIme(String newName){
        this.ime = newName;
        notifySubscribers(new EventModel(EventType.PROJECT_NAME, ime));
    }
    public void setAutor(String author) {
        this.autor = author;
        notifySubscribers(new EventModel(EventType.PROJECT_AUTHOR, author));
    }

@JsonIgnore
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
    public void registerSubscriber(ISubscriber Isubscriber) {
          subscribers.add(Isubscriber);
    }

    @Override
    public void removeSubscriber(ISubscriber Isubscriber) {
      subscribers.remove(Isubscriber);
    }

    @Override
    public void notifySubscribers(Object value) {
        for (ISubscriber subscriber : subscribers) {
            subscriber.update(value);
        }
    }

    @Override
    public String getIme() {
        return ime;
    }

    public String getAutor() {
        return autor;
    }


    public String getPutanja() {
        return putanja;
    }

    public void setPutanja(String putanja) {
        this.putanja = putanja;
    }

    public List<ISubscriber> getSubscribers() {
        return subscribers;
    }
}
