package raf.draft.dsw.gui.swing.view;

import lombok.Getter;
import lombok.Setter;
import raf.draft.dsw.controller.listeners.RoomListener;
import raf.draft.dsw.controller.observer.ISubscriber;
import raf.draft.dsw.model.structures.Building;
import raf.draft.dsw.model.structures.Room;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

@Setter
@Getter
public class RoomView extends JPanel  implements ISubscriber {
    private List<Painter> painterList = new ArrayList<>();
    private RoomListener roomListener;
    private Room room;
    public RoomView(Room room) {
        this.room = room;
        initialize();
    }
    private void initialize(){
        setBackground(Color.WHITE);
        this.setName(this.room.getIme());
        this.setLayout(new BorderLayout());
    }

    public Color getcolor(){
        if(this.room.getParent() instanceof Building building)
            return building.getColor();
        return Color.WHITE;
    }

    @Override
    public void update(Object value) {

    }
}
