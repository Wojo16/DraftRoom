package raf.draft.dsw.controller.actions;

import lombok.Getter;
import lombok.Setter;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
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
        else
        {
            System.err.println("File " + "images/ExitIcon.png" + " not found");
        }
        return icon;

    }


}
