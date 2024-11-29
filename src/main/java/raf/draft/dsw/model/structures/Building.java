package raf.draft.dsw.model.structures;

import lombok.Getter;
import lombok.Setter;
import raf.draft.dsw.controller.observer.IPublisher;
import raf.draft.dsw.controller.observer.ISubscriber;
import raf.draft.dsw.core.ApplicationFramework;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.nodes.DraftNodeComposite;

import java.awt.*;
import java.util.List;
import java.util.Random;

@Getter
@Setter
public class Building extends DraftNodeComposite implements IPublisher {
    private String ime;
    private String putanja;
    private Color color;
    private List<ISubscriber> subscribers;

    public Building(String ime, DraftNode parent) {
        super(ime, parent);
        this.ime = ime;
        Random rand = new Random();
        color = new Color(rand.nextInt(256), rand.nextInt(256), rand.nextInt(256));
        //ApplicationFramework.getInstance().getTabPublisher().addObserver(this);
    }

    public Building(String ime, DraftNode parent, List<DraftNode> children) {
        super(ime, parent, children);
    }

    @Override
    public void addChild(DraftNode child) {
        super.addChild(child);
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
