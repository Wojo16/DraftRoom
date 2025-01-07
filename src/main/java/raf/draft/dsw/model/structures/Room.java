package raf.draft.dsw.model.structures;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonTypeName;
import lombok.Getter;
import lombok.Setter;
import raf.draft.dsw.controller.commands.implementation.DeleteCommand;
import raf.draft.dsw.controller.commands.implementation.PasteCommand;
import raf.draft.dsw.controller.observer.IPublisher;
import raf.draft.dsw.controller.observer.ISubscriber;
import raf.draft.dsw.core.ApplicationFramework;
import raf.draft.dsw.gui.swing.tree.model.DraftTreeItem;
import raf.draft.dsw.gui.swing.view.MainFrame;
import raf.draft.dsw.model.events.EventModel;
import raf.draft.dsw.model.events.EventType;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.nodes.DraftNodeComposite;
import raf.draft.dsw.model.structures.roomelements.Prototype;
import raf.draft.dsw.model.structures.roomelements.RoomElement;

import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@JsonTypeName("Room")
public class Room extends DraftNodeComposite implements IPublisher {
    @JsonIgnore
    Icon icon ;
    @JsonIgnore
    Color color;
    private int locX =0;
    private int locY =0;
    private int dimX;
    private int dimY;
    private double scale = 1.0;
    private double initialScale = 1.0;
    private boolean roomsetted = false;
    private boolean initialized = false;
    private double scaleCmToPx;
    @JsonIgnore private final ArrayList<ISubscriber> subscribers = new ArrayList<>();
    @JsonIgnore private ArrayList<RoomElement> selectedElements = new ArrayList<>();
    @JsonIgnore private ArrayList<RoomElement> copyedElements = new ArrayList<>();
    @JsonIgnore Rectangle selectRectangle = new Rectangle();

    public Room() {
        super(null,null);
    }

    public Room(String ime, DraftNode parent) {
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
            DeleteCommand deleteCommand = new DeleteCommand(selectedElements, this);
            ApplicationFramework.getInstance().getGui().getCommandManager().addCommand(deleteCommand);
        }
        this.selectedElements.clear();
    }
    @Override
    public void addChild(DraftNode child){
        super.addChild(child);
        notifySubscribers(null);
    }

    @Override
    public void removeChild(DraftNode child) {
        super.removeChild(child);
        notifySubscribers(null);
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

    public void rotateElement(List<RoomElement> elements, int i){
        if(!elements.isEmpty()) {
            for (RoomElement r :elements) {
                if (getChildren().contains(r)) {
                  r.setRotation(r.getRotation()+i);
                }
            }

            notifySubscribers(new EventModel(EventType.ROTATEELEMENTS, null));
        }
    }

    public void copySelectedElements() {
        copyedElements.clear();
        copyedElements.addAll(selectedElements);
        //System.out.println(copyedElements);
    }

    public void pasteSelectedElements() {
        List<RoomElement> elements = new ArrayList<>();
        for(RoomElement element : copyedElements) {
            Prototype cloned = element.clone();
            RoomElement clonedElement = (RoomElement) cloned;
            int offsetX = element.getDimensionXinCm() / 10, offsetY = element.getDimensionYinCm() / 10;
            if(element.getLocationXinCm() + element.getDimensionXinCm() + offsetX > dimX) {
                offsetX *= -1;
                if(element.getLocationXinCm() + offsetX < 0) // try opposite offset or set to x=0
                    clonedElement.setLocationX(0);
                else clonedElement.setLocationX(element.getLocationXinCm() + offsetX);
            }else clonedElement.setLocationX(element.getLocationXinCm() + offsetX);
            if(element.getLocationYinCm() + element.getDimensionYinCm() + offsetY > dimY) {
                offsetY *= -1;
                if(element.getLocationYinCm() + offsetY < 0)
                    clonedElement.setLocationY(0);
                else clonedElement.setLocationX(element.getLocationYinCm() + offsetY);
            }

            clonedElement.setLocationY(element.getLocationYinCm() + offsetY);
            elements.add(clonedElement);

        }
        PasteCommand pasteCommand = new PasteCommand(this,elements);
        ApplicationFramework.getInstance().getGui().getCommandManager().addCommand(pasteCommand);
    }
    @JsonIgnore
    public List<RoomElement> getElements() {
        List<RoomElement> elements = new ArrayList<>();
        for(DraftNode node : super.getChildren())
            elements.add((RoomElement) node);
        return elements;
    }
    public void initialize() {
        if(initialized)return;
        initialized =true;
    }

    public boolean loadTemplate(File selectedFile) {
        Room room = ApplicationFramework.getInstance().getSerializer().loadPattern(selectedFile);
        if(room == null) return false;

        this.dimX = room.getDimX();
        this.dimY = room.getDimY();
        this.scaleCmToPx = room.getScaleCmToPx();
        this.roomsetted = room.isRoomsetted();
        super.setChildren(room.getChildren());
        notifySubscribers(null);
        return true;
    }
}
