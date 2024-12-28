package raf.draft.dsw.controller.state.concrete;

import raf.draft.dsw.controller.commands.implementation.ResizeCommand;
import raf.draft.dsw.controller.state.State;
import raf.draft.dsw.core.ApplicationFramework;
import raf.draft.dsw.gui.swing.view.MainFrame;
import raf.draft.dsw.gui.swing.view.RoomView;
import raf.draft.dsw.model.structures.roomelements.RoomElement;

import java.awt.*;
import java.awt.event.MouseEvent;

public class ResizeState implements State {
    private RoomElement resizingElement; private Point initialMousePoint;
    int orgX,orgY;

    @Override
    public void onMouseClick(Point point, RoomView roomView) {

    }

    @Override
    public void handleMouseWheel(RoomView roomView, double location) {

    }

    @Override
    public void handleMouseDrag(RoomView roomView, Point point) {
        if (resizingElement != null) {
            int deltaX = point.x - initialMousePoint.x;
            int deltaY = point.y - initialMousePoint.y;

            resizingElement.setDimensionX(Math.max(10, resizingElement.getDimensionXinCm() + deltaX));
            resizingElement.setDimensionY(Math.max(10, resizingElement.getDimensionYinCm() + deltaY));

            roomView.repaint();

            initialMousePoint = point;
        }
    }

    @Override
    public void mousePressed(RoomView roomView, Point p) {
    if(roomView.getRoom().getSelectedElements().size()!=1) {
        ApplicationFramework.getInstance().getMessageGenerator().generateError("Selectujte jedan element");
        return;
    }

    resizingElement = roomView.getRoom().getSelectedElements().getFirst();
        if (isInResizeZone(resizingElement, p)) {
            initialMousePoint = p;
        } else {
            resizingElement = null;
            return;
        }
        orgX =resizingElement.getDimensionXinCm();
        orgY = resizingElement.getDimensionYinCm();
    }

    private boolean isInResizeZone(RoomElement element, Point p) {
        int resizeMargin = 20; // Veličina resize zone
        int x = element.getLocationXinCm() + element.getDimensionXinCm() - resizeMargin;
        int y = element.getLocationYinCm() + element.getDimensionYinCm() - resizeMargin;

        return (p.x >= x && p.x <= x + resizeMargin) &&
                (p.y >= y && p.y <= y + resizeMargin);

    }

    @Override
    public void mouseReleased(RoomView roomView, Point p) {
        if(resizingElement == null)return;
        ResizeCommand resizeCommand = new ResizeCommand(resizingElement.getDimensionXinCm(), resizingElement.getDimensionYinCm(),orgX, orgY,resizingElement,roomView );
        ApplicationFramework.getInstance().getGui().getCommandManager().addCommand(resizeCommand);
    }


}
