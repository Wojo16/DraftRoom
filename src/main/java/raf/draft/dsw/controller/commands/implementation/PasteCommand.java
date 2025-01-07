package raf.draft.dsw.controller.commands.implementation;

import com.sun.tools.javac.Main;
import raf.draft.dsw.controller.commands.Command;
import raf.draft.dsw.gui.swing.tree.model.DraftTreeItem;
import raf.draft.dsw.gui.swing.view.MainFrame;
import raf.draft.dsw.model.structures.Room;
import raf.draft.dsw.model.structures.roomelements.RoomElement;

import java.util.ArrayList;
import java.util.List;

public class PasteCommand extends Command {
    private Room room;
    private DraftTreeItem temp1;
    private List<RoomElement> list1;

    public PasteCommand(Room room, List<RoomElement> list1) {
        this.room = room;
        this.temp1 = MainFrame.getInstance().getDraftTree().getTreeItem(room);
        this.list1 = new ArrayList<>(list1);
    }

    @Override
    public void doCommand() {
        for(RoomElement roomElement : list1) {
            MainFrame.getInstance().getDraftTree().addChild(temp1,roomElement);
            room.addChild(roomElement);
        }
    }

    @Override
    public void undoCommand() {
        for(RoomElement roomElement : list1) {
            DraftTreeItem temp2 = MainFrame.getInstance().getDraftTree().getTreeItem(roomElement);
            MainFrame.getInstance().getDraftTree().removeChild(temp2);
            room.removeChild(roomElement);
        }
    }
}
