package raf.draft.dsw.gui.swing.view.painters;

import raf.draft.dsw.model.structures.roomelements.RoomElement;
import raf.draft.dsw.model.structures.roomelements.Toilet;

import java.awt.*;
import java.awt.geom.AffineTransform;

public class ToiletPainterElement extends PainterElement {
    public ToiletPainterElement(RoomElement roomElement) {
        super(roomElement);
    }
    @Override
    public void paint(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;
        AffineTransform original = g2d.getTransform();
        applyTransform(g2d);
        int rectWidth = roomElement.getDimensionX();
        int rectHeight = roomElement.getDimensionY() / 2;
        int centerX = roomElement.getLocationX() + rectWidth / 2;
        int centerY = roomElement.getLocationY();
        g2d.drawRect(roomElement.getLocationX(), roomElement.getLocationY(), rectWidth, rectHeight);
        int arcX = roomElement.getLocationX();
        int arcY = roomElement.getLocationY() + rectHeight;
        int arcWidth = rectWidth;
        int arcHeight = rectHeight;
        g2d.drawArc(arcX,arcY,arcWidth,arcHeight, 180, 180);
        g2d.drawLine(roomElement.getLocationX(),roomElement.getLocationY()+ roomElement.getDimensionY()/2,roomElement.getLocationX(),roomElement.getLocationY()+3*rectHeight/2);
        g2d.drawLine(roomElement.getLocationX()+rectWidth,roomElement.getLocationY()+ roomElement.getDimensionY()/2,roomElement.getLocationX()+rectWidth,roomElement.getLocationY()+3*rectHeight/2);
        int circleDiameter = rectWidth / 3;
        int circleX = centerX - circleDiameter / 2;
        int circleY = arcY + arcHeight / 2 - circleDiameter / 2;
        g2d.drawOval(circleX, circleY, circleDiameter, circleDiameter);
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
