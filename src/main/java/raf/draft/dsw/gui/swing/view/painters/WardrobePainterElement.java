package raf.draft.dsw.gui.swing.view.painters;

import raf.draft.dsw.model.structures.roomelements.RoomElement;
import raf.draft.dsw.model.structures.roomelements.Wardrobe;

import java.awt.*;
import java.awt.geom.AffineTransform;

public class WardrobePainterElement extends PainterElement {
    public WardrobePainterElement(RoomElement roomElement) {
        super(roomElement);
    }
    @Override
    public void paint(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;
        AffineTransform original = g2d.getTransform();
        applyTransform(g2d);

        g2d.drawRect(roomElement.getLocationX(), roomElement.getLocationY(),
                roomElement.getDimensionX(), roomElement.getDimensionY());

        int centerX = roomElement.getLocationX() + roomElement.getDimensionX() / 2;
        g2d.drawLine(centerX, roomElement.getLocationY(),
                centerX, roomElement.getLocationY() + roomElement.getDimensionY());

        int pointSize = 6;
        int halfPointSize = pointSize / 2;
        int offsetY = roomElement.getDimensionY() / 2;
        int horizontalOffset = roomElement.getDimensionX() / 8;

        int leftPointX = centerX - horizontalOffset - halfPointSize;
        int leftPointY = roomElement.getLocationY() + offsetY - halfPointSize;
        g2d.fillOval(leftPointX, leftPointY, pointSize, pointSize);

        int rightPointX = centerX + horizontalOffset - halfPointSize;
        int rightPointY = roomElement.getLocationY() + offsetY - halfPointSize;
        g2d.fillOval(rightPointX, rightPointY, pointSize, pointSize);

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
