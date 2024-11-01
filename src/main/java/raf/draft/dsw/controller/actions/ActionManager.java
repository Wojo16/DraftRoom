package raf.draft.dsw.controller.actions;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class ActionManager {
    private ExitAction exitAction = new ExitAction();
    private AboutUsAction aboutUsAction = new AboutUsAction();

    public ActionManager() {
    }

}
