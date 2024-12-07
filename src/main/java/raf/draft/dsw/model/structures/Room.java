package raf.draft.dsw.model.structures;

import lombok.Getter;
import lombok.Setter;
import raf.draft.dsw.controller.observer.IPublisher;
import raf.draft.dsw.controller.observer.ISubscriber;
import raf.draft.dsw.gui.swing.tree.model.DraftTreeItem;
import raf.draft.dsw.gui.swing.view.MainFrame;
import raf.draft.dsw.model.events.EventModel;
import raf.draft.dsw.model.events.EventType;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.nodes.DraftNodeComposite;
import raf.draft.dsw.model.nodes.Leaf;
import raf.draft.dsw.model.structures.roomelements.RoomElement;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

@Getter
@Setter
public class Room extends DraftNodeComposite implements IPublisher {
    Icon icon ;
    Color color;
    private int dimX;
    private int dimY;
    private double scale = 1.0;
    private double initialScale = 1.0;
    private boolean roomsetted = false;
    private double scaleCmToPx;
    private final ArrayList<ISubscriber> subscribers = new ArrayList<>();
    private ArrayList<RoomElement> selectedElements = new ArrayList<>();
    private Rectangle selectRectangle = new Rectangle();
    private int offsetX = 0; // Horizontalni pomak sobe
    private int offsetY = 0; // Vertikalni pomak sobe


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


    public void setSelectRectangle(Rectangle selectRectangle) {
        this.selectRectangle = selectRectangle;

        notifySubscribers(new EventModel(EventType.SELECTRECTSET, null));
    }

    public void setDimensions(int width, int height, int panelwidth1, int panelheight1) {
        this.dimX = width;
        this.dimY = height;
        this.scale = 1;
        this.initialScale = scale;
        this.roomsetted = true;
        this.scaleCmToPx = calculateScale(panelwidth1,panelheight1);
        notifySubscribers(new EventModel(EventType.DIMENSIONSET, null));

    }

    private double calculateScale(int width1, int height1) {
        double scaleX = (double) width1 / this.dimX;
        double scaleY = (double) height1 / this.dimY;
        return Math.min(scaleX, scaleY);
    }

    public void setScale(double scale) {
        double min = 0.01+ initialScale/10;
        double max = initialScale*10;
        this.scale = Math.max(min,Math.min(scale, max));

    }
    public void deleteSelected(){
        if(!selectedElements.isEmpty()) {
            for (RoomElement r :selectedElements) {
                if (getChildren().contains(r)) {
                    DraftTreeItem treeItem = MainFrame.getInstance().getDraftTree().getTreeItem(r);
                    MainFrame.getInstance().getDraftTree().removeChild(treeItem);
                    this.removeChild(r);

                }
            }
            selectedElements.clear();
        }
    }
    @Override
    public void removeChild(DraftNode child) {
        super.removeChild(child);
        notifySubscribers(new EventModel(EventType.DELETEDELEMENT, null));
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

    public void rotateElement(int i){
        if(!selectedElements.isEmpty()) {
            for (RoomElement r :selectedElements) {
                if (getChildren().contains(r)) {
                  r.setRotation(r.getRotation()+i);
                }
            }

            notifySubscribers(new EventModel(EventType.ROTATEELEMENTS, null));
        }
    }
}
