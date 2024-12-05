package raf.draft.dsw.controller.actions.toolbaractions;

import javax.swing.*;
import java.awt.*;
import java.net.URL;

public abstract class AbstractRoomAction extends AbstractAction {
    private static AbstractRoomAction lastExecutedAction;

    protected void setAsLastExecuted() {
        lastExecutedAction = this;
    }

    public static AbstractRoomAction getLastExecutedAction() {
        return lastExecutedAction;
    }
    public Icon loadIcon(String path){
        Icon icon = null;
        URL ImageURL = getClass().getResource(path);
        if(ImageURL != null)
        {
            Image img = new ImageIcon(ImageURL).getImage();
            Image newImg = img.getScaledInstance(30, 30, Image.SCALE_SMOOTH);
            icon = new ImageIcon(newImg);
        }
        return icon;

    }
}
