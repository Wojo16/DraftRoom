package raf.draft.dsw.controller.actions;

import lombok.Getter;
import lombok.Setter;
import raf.draft.dsw.controller.actions.roomactions.*;
import raf.draft.dsw.controller.actions.toolbaractions.*;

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
    private CopyStateAction copyStateAction;
    private DeleteStateAction deleteStateAction;
    private EditRoomStateAction editRoomStateAction;
    private EditStateAction editStateAction;
    private MoveStateAction moveStateAction;
    private ResizeStateAction resizeStateAction;
    private RotateLeftAction rotateLeftStateAction;
    private RotateRightAction rotateRightStateAction;
    private SelectStateAction  selectStateAction;
    private ZoomStateAction zoomStateAction;
    private PasteStateAction pasteStateAction;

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
        copyStateAction = new CopyStateAction();
        deleteStateAction = new DeleteStateAction();
        editRoomStateAction = new EditRoomStateAction();
        editStateAction = new EditStateAction();
        moveStateAction = new MoveStateAction();
        resizeStateAction = new ResizeStateAction();
        rotateLeftStateAction = new RotateLeftAction();
        rotateRightStateAction = new RotateRightAction();
        zoomStateAction = new ZoomStateAction();
        pasteStateAction= new PasteStateAction();

    }
}
