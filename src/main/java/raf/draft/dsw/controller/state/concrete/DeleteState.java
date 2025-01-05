package raf.draft.dsw.controller.state.concrete;

import raf.draft.dsw.controller.commands.implementation.DeleteCommand;
import raf.draft.dsw.controller.state.State;
import raf.draft.dsw.core.ApplicationFramework;
import raf.draft.dsw.gui.swing.tree.model.DraftTreeItem;
import raf.draft.dsw.gui.swing.view.MainFrame;
import raf.draft.dsw.gui.swing.view.RoomView;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.structures.roomelements.RoomElement;

import java.awt.*;
import java.awt.event.MouseEvent;

public class DeleteState implements State {


    @Override
    public void onMouseClick(Point p, RoomView roomView) {

        for(DraftNode dr: roomView.getRoom().getChildren()){
            int locx =((RoomElement)dr).getLocationXinCm();
            int locy =((RoomElement)dr).getLocationYinCm();
            int dimx =((RoomElement)dr).getDimensionXinCm();
            int dimy =((RoomElement)dr).getDimensionYinCm();


            if (p.getX() >= locx && p.getX() <= locx + dimx &&
                    p.getY() >= locy && p.getY() <= locy + dimy) {
                System.out.println(dr);
                DeleteCommand deleteCommand = new DeleteCommand(dr, roomView.getRoom());
                ApplicationFramework.getInstance().getGui().getCommandManager().addCommand(deleteCommand);
                DraftTreeItem treeItem = MainFrame.getInstance().getDraftTree().getTreeItem(dr);
                MainFrame.getInstance().getDraftTree().removeChild(treeItem);
                roomView.getPainterList().remove(dr);
                return;
            }
        }
    }

    @Override
    public void handleMouseWheel(RoomView roomView, double location) {

    }

    @Override
    public void handleMouseDrag(RoomView roomView, Point point) {

    }

    @Override
    public void mousePressed(RoomView roomView,Point p) {

    }

    @Override
    public void mouseReleased(RoomView roomView, Point p) {

    }


}
