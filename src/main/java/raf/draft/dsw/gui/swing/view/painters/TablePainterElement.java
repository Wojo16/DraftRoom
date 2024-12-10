package raf.draft.dsw.gui.swing.view.painters;

import raf.draft.dsw.model.structures.roomelements.RoomElement;
import raf.draft.dsw.model.structures.roomelements.Table;

import java.awt.*;
import java.awt.geom.AffineTransform;

public class TablePainterElement extends PainterElement {
    public TablePainterElement(RoomElement roomElement) {
        super(roomElement);
    }
    @Override
    public void paint(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;
        AffineTransform original = g2d.getTransform();
        applyTransform(g2d);
        g2d.drawRect(roomElement.getLocationX(), roomElement.getLocationY(),
                roomElement.getDimensionX(), roomElement.getDimensionX()); // Kvadrat
        int pointSize = 6;
        int offset = 10;
        int topLeftX = roomElement.getLocationX() + offset - pointSize / 2;
        int topLeftY = roomElement.getLocationY() + offset - pointSize / 2;
        g2d.fillOval(topLeftX, topLeftY, pointSize, pointSize);
        int topRightX = roomElement.getLocationX() + roomElement.getDimensionX() - offset - pointSize / 2;
        int topRightY = roomElement.getLocationY() + offset - pointSize / 2;
        g2d.fillOval(topRightX, topRightY, pointSize, pointSize);
        int bottomLeftX = roomElement.getLocationX() + offset - pointSize / 2;
        int bottomLeftY = roomElement.getLocationY() + roomElement.getDimensionX() - offset - pointSize / 2;
        g2d.fillOval(bottomLeftX, bottomLeftY, pointSize, pointSize);
        int bottomRightX = roomElement.getLocationX() + roomElement.getDimensionX() - offset - pointSize / 2;
        int bottomRightY = roomElement.getLocationY() + roomElement.getDimensionX() - offset - pointSize / 2;
        g2d.fillOval(bottomRightX, bottomRightY, pointSize, pointSize);
        if (roomElement.isSelected()) {
            g2d.setColor(new Color(102, 178, 255)); //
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
                    roomElement.getDimensionX() + 8, roomElement.getDimensionX() + 8);
        }
        g2d.setColor(Color.BLACK);
        g2d.setStroke(new BasicStroke(1));
        g2d.setTransform(original);
    }
}
