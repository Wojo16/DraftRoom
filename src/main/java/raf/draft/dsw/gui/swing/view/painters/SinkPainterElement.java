package raf.draft.dsw.gui.swing.view.painters;
import raf.draft.dsw.model.structures.roomelements.RoomElement;
import raf.draft.dsw.model.structures.roomelements.Sink;

import java.awt.*;
import java.awt.geom.AffineTransform;

public class SinkPainterElement extends PainterElement {
    public SinkPainterElement(RoomElement roomElement) {
        super(roomElement);
    }
    @Override
    public void paint(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;
        AffineTransform original = g2d.getTransform();
        applyTransform(g2d);
        int triangleHeight = roomElement.getDimensionY();
        int triangleBase = roomElement.getDimensionX();
        int centerX = roomElement.getLocationX() + roomElement.getDimensionX() / 2;
        int centerY = roomElement.getLocationY() + roomElement.getDimensionY() / 2;
        int bottomX = centerX;
        int bottomY = centerY + triangleHeight / 2;
        int leftX = centerX - triangleBase / 2;
        int leftY = centerY - triangleHeight / 2;
        int rightX = centerX + triangleBase / 2;
        int rightY = centerY - triangleHeight / 2;
        int[] xPoints = {bottomX, leftX, rightX};
        int[] yPoints = {bottomY, leftY, rightY};
        g2d.drawPolygon(xPoints, yPoints, 3);
        int pointSize = 6;
        int halfPointSize = pointSize / 2;
        g2d.fillOval(centerX - halfPointSize, centerY - halfPointSize, pointSize, pointSize);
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
