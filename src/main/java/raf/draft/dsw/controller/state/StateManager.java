package raf.draft.dsw.controller.state;

import raf.draft.dsw.controller.state.concrete.*;

public class StateManager {
    private State currentState;
    private AddState addState;
    private CopyPasteState copyPasteState;
    private DeleteState deleteState;
    private EditState editState;
    private EditRoomState editRoomState;
    private MoveState moveState;
    private ResizeState resizeState;
    private RotateState rotateState;
    private SelectState selectState;
    private ZoomState zoomState;

    public StateManager() {
        initStates();
    }

    private void initStates() {
        addState = new AddState();
        copyPasteState = new CopyPasteState();
        deleteState = new DeleteState();
        editState = new EditState();
        editRoomState = new EditRoomState();
        moveState = new MoveState();
        resizeState = new ResizeState();
        rotateState = new RotateState();
        selectState = new SelectState();
        zoomState = new ZoomState();
        currentState = editRoomState;
    }
    public State getCurrent(){
        return currentState;
    }

    public void setAddState(String string) {
        this.currentState = addState;
    }

    public void setCopyPasteState() {
        this.currentState = copyPasteState;
    }

    public void setDeleteState() {
        this.currentState = deleteState;
    }

    public void setEditState() {
        this.currentState = editState;
    }

    public void setEditRoomState() {
        this.currentState = editRoomState;
    }

    public void setMoveState() {
        this.currentState = moveState;
    }

    public void setResizeState() {
        this.currentState = resizeState;
    }

    public void setRotateState() {
        this.currentState = rotateState;
    }

    public void setSelectState() {
        this.currentState = selectState;
    }

    public void setZoomState() {
        this.currentState = zoomState;
    }
}
