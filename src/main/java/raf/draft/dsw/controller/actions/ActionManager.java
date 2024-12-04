package raf.draft.dsw.controller.actions;

import lombok.Getter;
import lombok.Setter;
import raf.draft.dsw.controller.actions.roomactions.*;
import raf.draft.dsw.controller.state.concrete.DeleteState;

import javax.swing.text.DefaultEditorKit;

@Setter
@Getter
public class ActionManager {
    private ExitAction exitAction;
    private AboutUsAction aboutUsAction;
    private NewProjectAction newProjectAction;
    private NewBuildingAction newBuildingAction;
    private NewRoomAction newRoomAction;
    private RemoveAction removeAction;
    private AutorAction autorAction ;
    private ChangePath changePathAction;
    private NameAction nameAction;
    private AddStateAction addStateAction;
    private CopyPasteStateAction copyPasteStateAction;
    private DeleteStateAction deleteStateAction;
    private EditRoomStateAction editRoomStateAction;
    private EditStateAction editStateAction;
    private MoveStateAction moveStateAction;
    private ResizeStateAction resizeStateAction;
    private RotateStateAction rotateStateAction;
    private SelectStateAction  selectStateAction;

    public ActionManager() {
        exitAction = new ExitAction();
        aboutUsAction = new AboutUsAction();
        newProjectAction = new NewProjectAction();
        newBuildingAction = new NewBuildingAction();
        newRoomAction = new NewRoomAction();
        removeAction = new RemoveAction();
        autorAction = new AutorAction();
        changePathAction = new ChangePath();
        nameAction = new NameAction();
        addStateAction = new AddStateAction();
        selectStateAction = new SelectStateAction();
        copyPasteStateAction = new CopyPasteStateAction();
        deleteStateAction = new DeleteStateAction();
        editRoomStateAction = new EditRoomStateAction();
        editStateAction = new EditStateAction();
        moveStateAction = new MoveStateAction();
        resizeStateAction = new ResizeStateAction();
        rotateStateAction = new RotateStateAction();
    }
}
