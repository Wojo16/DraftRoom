package raf.draft.dsw.gui.swing.view;

import lombok.Getter;
import lombok.Setter;
import raf.draft.dsw.controller.listeners.RoomListener;
import raf.draft.dsw.controller.observer.ISubscriber;
import raf.draft.dsw.controller.state.StateManager;
import raf.draft.dsw.gui.swing.view.painters.BedPainterElement;
import raf.draft.dsw.gui.swing.view.painters.DoorPainterElement;
import raf.draft.dsw.gui.swing.view.painters.PainterElement;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.structures.Building;
import raf.draft.dsw.model.structures.Room;
import raf.draft.dsw.model.structures.roomelements.*;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;

@Setter
@Getter
public class RoomView extends JPanel  implements ISubscriber {
    private List<PainterElement> painterList = new ArrayList<>();
    private RoomListener roomListener;
    private Room room;
    private RoomElement element  = null;
    public RoomView(Room room) {
        this.room = room;
        initialize();
    }
    private void initialize(){

        setBackground(Color.WHITE);
        this.setName(this.room.getIme());
        this.setLayout(new BorderLayout());
        this.room.registerSubscriber(this);
        this.addMouseListener(new RoomListener(this));
    }

    public Color getcolor(){
        if(this.room.getParent() instanceof Building building)
            return building.getColor();
        return Color.WHITE;
    }
    public void refreshlist(){
            painterList.clear();
            for(DraftNode element: this.room.getChildren()){
                if(element instanceof Bed bed) painterList.add(new BedPainterElement(bed));
                if(element instanceof Door door) painterList.add(new DoorPainterElement(door));
                if(element instanceof Sink sink) painterList.add(new BedPainterElement(sink));
                if(element instanceof Wardrobe wardrobe) painterList.add(new BedPainterElement(wardrobe));
                if(element instanceof Table table) painterList.add(new BedPainterElement(table));
                if(element instanceof Toilet toilet) painterList.add(new BedPainterElement(toilet));
                if(element instanceof WashingMachine washingMachine) painterList.add(new BedPainterElement(washingMachine));
                if(element instanceof Bath bath) painterList.add(new BedPainterElement(bath));
                if(element instanceof Boiler boiler) painterList.add(new BedPainterElement(boiler));
            }
            repaint();

    }
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        int roomW = (int) (room.getDimX()*room.getScale());
        int roomH = (int) (room.getDimY()*room.getScale());
        g2d.drawRect((getWidth()-roomW)/2, (getHeight()-roomH)/2, roomW, roomH);
        for (PainterElement p :painterList){
            p.paint(g);
        }
    }

    @Override
    public void update(Object value) {
     repaint();
    }



}
