package raf.draft.dsw.controller.actions;

import lombok.Getter;
import lombok.Setter;
import raf.draft.dsw.controller.actions.roomactions.AddStateAction;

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
    }

}
