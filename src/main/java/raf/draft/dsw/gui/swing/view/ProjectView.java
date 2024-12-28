package raf.draft.dsw.gui.swing.view;

import lombok.Getter;
import lombok.Setter;
import raf.draft.dsw.controller.commands.implementation.RotateCommand;
import raf.draft.dsw.controller.observer.ISubscriber;
import raf.draft.dsw.controller.state.StateManager;
import raf.draft.dsw.core.ApplicationFramework;
import raf.draft.dsw.gui.swing.tree.model.DraftTreeItem;
import raf.draft.dsw.model.events.EventModel;
import raf.draft.dsw.model.events.EventType;
import raf.draft.dsw.model.structures.Building;
import raf.draft.dsw.model.structures.Project;
import raf.draft.dsw.model.structures.Room;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;

@Getter
@Setter
public class ProjectView extends JPanel implements ISubscriber {
    private Room room;
    private Project project;
    private JLabel labelProject;
    private JLabel labelProjectAuthor;
    private JLabel labelBuilding;
    private StateManager stateManager;
    public ProjectView() {
        initialize();
        initializeGUI();

    }
    public void onMouseClick(RoomView roomView, Point p){
        this.stateManager.getCurrent().onMouseClick(p, roomView);
    }
    private void initialize() {
        updateProject(MainFrame.getInstance().getTabPaneModel().getProject());
        MainFrame.getInstance().getTabPaneModel().registerSubscriber(this);
    }
    private void initializeGUI(){
        stateManager = new StateManager();
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        this.setAlignmentX(LEFT_ALIGNMENT);
        this.labelProject = new JLabel();
        this.labelProjectAuthor = new JLabel();
        this.labelBuilding = new JLabel();
        updateProjectLabel();
        updateProjectAuthorLabel();
        updateBuildingLabel();
        add(labelProject);
        add(labelProjectAuthor);
        add(labelBuilding);
    }
    private void updateProjectLabel(){
        String projectName = project != null ? project.getIme() : "/";
        labelProject.setText("Project: " + projectName);
    }

    private void updateProjectAuthorLabel(){
        String projectAuthor = project != null ? project.getAutor(): "/";
        labelProjectAuthor.setText("Author: " + projectAuthor);
    }
    private void updateProject(Project newProject){
        if(this.project != null)
            this.project.removeSubscriber(this);
        this.project = newProject;
        if(this.project != null)
            this.project.registerSubscriber(this);
    }

    public void refresh(){
        updateProjectLabel();
        updateProjectAuthorLabel();
        updateBuildingLabel();
    }
    @Override
    public void update(Object value) {

        if(value instanceof EventModel event) {
            if (event.getType() == EventType.PROJECT_SET) {
                if (event.getValue() instanceof Project newProject)
                    updateProject(newProject);
                else if(event.getValue() == null)
                    updateProject(null);
                refresh();
            }
            else if(event.getType() == EventType.PROJECT_NAME)
                updateProjectLabel();
            else if (event.getType() == EventType.PROJECT_AUTHOR)
                updateProjectAuthorLabel();

        if(event.getType() == EventType.TAB_SELECTED){
            if(event.getValue() instanceof RoomView tab) {
                setRoom(tab.getRoom());
            }else if(event.getValue() == null)
                setRoom(null);
            refresh();
        }
        if(event.getType() == EventType.TAB_DELETE){
            if(event.getValue() instanceof RoomView deletedTab) {
                if(deletedTab.getRoom() != null && deletedTab.getRoom() == this.room){
                    this.room = null;
                    refresh();
                }
            }
        }
        if(event.getType() == EventType.BUILDING_NAME)
            updateBuildingLabel();
        }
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
        this.stateManager = new StateManager();
    }

    public void startAddElementState() {
        if(!room.isRoomsetted()) return;
        this.stateManager.setAddState();

    }

    public void startZoomState() {
        if(!room.isRoomsetted()) return;
        this.stateManager.setZoomState();
    }
    public void onMouseDrag(RoomView roomView,Point p){
        stateManager.getCurrent().handleMouseDrag(roomView,p);
    }
    public void onMouseWheel(RoomView roomView, double v) {
      stateManager.getCurrent().handleMouseWheel(roomView,v);
    }

    public void startSelectState() {
        if(!room.isRoomsetted()) return;
        this.stateManager.setSelectState();
    }

    public void startResizeState() {
        if(!room.isRoomsetted()) return;
        this.stateManager.setResizeState();
    }

    public void startCopyPasteState() {
        if(!room.isRoomsetted()) return;

        this.stateManager.setCopyPasteState();
    }

    public void startDeliteState() {
        if(!room.isRoomsetted()) return;
        room.deleteSelected();
        this.stateManager.setDeleteState();

    }

    public void startEditState() {
        if(!room.isRoomsetted()) return;
        this.stateManager.setEditState();
    }

    public void startMoveState() {
        if(!room.isRoomsetted()) return;
        this.stateManager.setMoveState();
    }

    public void onMousePresed(RoomView roomView, Point p) {
        stateManager.getCurrent().mousePressed(roomView,p);
    }
    public void onMouseReleased(RoomView roomView, Point  p) {
        stateManager.getCurrent().mouseReleased(roomView, p);
    }

    public void startRotateState(int i) {
        RotateCommand rotateCommand = new RotateCommand(room,i);
        ApplicationFramework.getInstance().getGui().getCommandManager().addCommand(rotateCommand);
    }

    public void startCopyState() {
        if(room.getSelectedElements().isEmpty()){
            stateManager.setCopyPasteState();
        }else{
             room.copySelectedElements();
        }


    }

    public void startPasteState() {
        room.pasteSelectedElements();
    }
}
