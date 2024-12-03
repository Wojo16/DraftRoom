package raf.draft.dsw.controller.state;

import raf.draft.dsw.gui.swing.view.RoomView;

import java.awt.event.MouseEvent;

public interface State  {
    public void onMouseClick(MouseEvent e, RoomView roomView);

}
