package raf.draft.dsw.gui.swing.view;

import lombok.Getter;
import lombok.Setter;
import raf.draft.dsw.model.structures.Building;
import raf.draft.dsw.model.structures.Room;

import javax.swing.*;
import java.awt.*;

@Setter
@Getter
public class Tab extends JPanel {
    private Room room;
    public Tab(Room room) {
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
}
