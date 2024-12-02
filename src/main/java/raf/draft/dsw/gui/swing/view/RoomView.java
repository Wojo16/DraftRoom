package raf.draft.dsw.gui.swing.view;

import raf.draft.dsw.controller.actions.AbstractRoomAction;
import raf.draft.dsw.controller.actions.NewRoomAction;
import raf.draft.dsw.controller.listeners.RoomListener;
import raf.draft.dsw.controller.observer.ISubscriber;
import raf.draft.dsw.controller.state.StateManager;
import raf.draft.dsw.model.events.EventModel;
import raf.draft.dsw.model.events.EventType;
import raf.draft.dsw.model.messages.Message;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.structures.Building;
import raf.draft.dsw.model.structures.Project;
import raf.draft.dsw.model.structures.Room;
import raf.draft.dsw.model.structures.roomelements.Bed;
import raf.draft.dsw.model.structures.roomelements.Boiler;
import raf.draft.dsw.model.structures.roomelements.RoomElement;

import javax.management.BadAttributeValueExpException;
import javax.swing.*;
import java.util.ArrayList;
import java.util.List;

public class RoomView extends JPanel implements ISubscriber {
    private Room room;
    private JLabel labelBuilding;
    private List<Painter> painterList = new ArrayList<>();
    private RoomListener roomListener;
    public RoomView() {
        initialize();
        initializeGUI();
    }
    private void initialize(){
        MainFrame.getInstance().getTabPaneModel().registerSubscriber(this);
    }
    private void initializeGUI(){
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        this.setAlignmentX(LEFT_ALIGNMENT);
        labelBuilding = new JLabel();
        updateBuildingLabel();
        add(labelBuilding);
        roomListener = new RoomListener(this);
    }
    private void updateBuildingLabel(){
        String buildingName = "/";
        if(this.room != null && this.room.getParent() instanceof Building building)
            buildingName = building.getIme();
        labelBuilding.setText("Building: " + buildingName);
    }
    private void setRoom(Room room){
        if(this.room != null) {
            if (this.room.getParent() instanceof Building building)
                building.removeSubscriber(this);
        }
        this.room = room;
        if(this.room != null){
            if(this.room.getParent() instanceof Building building)
                building.registerSubscriber(this);
        }
    }
    public void refresh(){
        updateBuildingLabel();
    }



    @Override
    public void update(Object value) {
        if(value instanceof EventModel event){
            if(event.getType() == EventType.TAB_SELECTED){
                if(event.getValue() instanceof Tab tab) {
                    setRoom(tab.getRoom());
                }else if(event.getValue() == null)
                    setRoom(null);
                refresh();
            }
            if(event.getType() == EventType.TAB_DELETE){
                if(event.getValue() instanceof Tab deletedTab) {
                    if(deletedTab.getRoom() != null && deletedTab.getRoom() == this.room){
                        this.room = null;
                        refresh();
                    }
                }
            }
            if(event.getType() == EventType.BUILDING_NAME)
                updateBuildingLabel();
        }
        else if(value instanceof RoomElement roomElement){
            if(value instanceof Bed){
                System.out.println("bedddd");
            }
        }
    }
}
