package raf.draft.dsw.gui.swing.view.painters;

import raf.draft.dsw.model.structures.roomelements.RoomElement;
import raf.draft.dsw.model.structures.roomelements.WashingMachine;

import java.awt.*;
import java.awt.geom.AffineTransform;

public class WashingMachinePainterElement extends PainterElement {
    public WashingMachinePainterElement(RoomElement roomElement) {
        super(roomElement);
    }

    @Override
    public void paint(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;
        AffineTransform original = g2d.getTransform();
        applyTransform(g2d);

        g2d.drawRect(roomElement.getLocationX(), roomElement.getLocationY(),
                roomElement.getDimensionX(), roomElement.getDimensionY());

        int ellipseX = roomElement.getLocationX() + roomElement.getDimensionX() / 4;
        int ellipseY = roomElement.getLocationY() + roomElement.getDimensionY() / 4;
        int ellipseWidth = roomElement.getDimensionX() / 2;
        int ellipseHeight = roomElement.getDimensionY() / 2;

        g2d.drawOval(ellipseX, ellipseY, ellipseWidth, ellipseHeight);

        if (roomElement.isSelected()) {
            g2d.setColor(new Color(102, 178, 255));
            float[] dashPattern = {10, 5};
            g2d.setStroke(new BasicStroke(
                    1,
                    BasicStroke.CAP_BUTT,
                    BasicStroke.JOIN_MITER,
                    10.0f,
                    dashPattern,
                    0.0f
            ));
            g2d.drawRect(roomElement.getLocationX() - 4, roomElement.getLocationY() - 4,
                    roomElement.getDimensionX() + 8, roomElement.getDimensionY() + 8);
        }

        g2d.setColor(Color.BLACK);
        g2d.setStroke(new BasicStroke(1));
        g2d.setTransform(original);

    }

}
