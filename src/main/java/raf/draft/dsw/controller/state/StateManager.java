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

    public void setAddState(AddState addState) {
        this.currentState = addState;
    }

    public void setCopyPasteState(CopyPasteState copyPasteState) {
        this.currentState = copyPasteState;
    }

    public void setDeleteState(DeleteState deleteState) {
        this.currentState = deleteState;
    }

    public void setEditState(EditState editState) {
        this.currentState = editState;
    }

    public void setEditRoomState(EditRoomState editRoomState) {
        this.currentState = editRoomState;
    }

    public void setMoveState(MoveState moveState) {
        this.currentState = moveState;
    }

    public void setResizeState(ResizeState resizeState) {
        this.currentState = resizeState;
    }

    public void setRotateState(RotateState rotateState) {
        this.currentState = rotateState;
    }

    public void setSelectState(SelectState selectState) {
        this.currentState = selectState;
    }

    public void setZoomState(ZoomState zoomState) {
        this.currentState = zoomState;
    }
}
