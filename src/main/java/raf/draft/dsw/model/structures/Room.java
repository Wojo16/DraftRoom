package raf.draft.dsw.model.structures;

import lombok.Getter;
import lombok.Setter;
import raf.draft.dsw.controller.observer.IPublisher;
import raf.draft.dsw.controller.observer.ISubscriber;
import raf.draft.dsw.gui.swing.view.MainFrame;
import raf.draft.dsw.model.events.EventModel;
import raf.draft.dsw.model.events.EventType;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.nodes.DraftNodeComposite;
import raf.draft.dsw.model.nodes.Leaf;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.concurrent.Flow;

@Getter
@Setter
public class Room extends DraftNodeComposite implements IPublisher {
    Icon icon ;
    Color color;
    private int dimX;
    private int dimY;
    private double scale = 1.0;
    private boolean dimensionsbool = false;
    private final ArrayList<ISubscriber> subscribers = new ArrayList<>();

    public Room(String ime,DraftNode parent) {
        super(ime,parent);
        this.dimX =0;
        this.dimY =0;
        if(parent instanceof Building){
            color = ((Building) parent).getColor();
        }else color = Color.WHITE;

        Image img = new ImageIcon("/images/interior-design.png").getImage();
        Image newImg = img.getScaledInstance(30, 30, Image.SCALE_DEFAULT);
        icon = new ImageIcon(newImg);


    }
    public void setdIMENSIONS(int dimX,int dimY){
        this.dimX = dimX;
        this.dimY = dimY;
    }

    public void setDimensions(int width, int height, int width1, int height1) {
        this.dimX = width;
        this.dimY = height;
        this.scale = calculateScale(width1,height1);
        this.dimensionsbool = true;
        notifySubscribers(new EventModel(EventType.DIMENSIONSET, null));

    }

    private double calculateScale(int width1, int height1) {
        double scaleX = (double) width1 / this.dimX;
        double scaleY = (double) height1 / this.dimY;
        return Math.min(scaleX, scaleY);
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
      for(ISubscriber subscriber : subscribers){
          subscriber.update(value);
      }
    }
}
