package raf.draft.dsw.controller.actions;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class ActionManager {
    private ExitAction exitAction = new ExitAction();
    private AboutUsAction aboutUsAction = new AboutUsAction();
    private NewProjectAction newProjectAction = new NewProjectAction();
    private NewBuildingAction newBuildingAction = new NewBuildingAction();
    private NewRoomAction newRoomAction = new NewRoomAction();
    private RemoveAction removeAction = new RemoveAction();

    public ActionManager() {
        exitAction = new ExitAction();
        aboutUsAction = new AboutUsAction();
    }

}
