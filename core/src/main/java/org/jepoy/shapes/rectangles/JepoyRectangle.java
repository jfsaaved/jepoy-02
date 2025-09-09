package org.jepoy.shapes.rectangles;

import com.badlogic.gdx.math.Rectangle;

public abstract class JepoyRectangle {

    Rectangle rectangle;

    public JepoyRectangle(float x, float y, float w, float h) {
        rectangle = new Rectangle(x, y, w, h);
    }

    public Rectangle getRectangle() {
        return rectangle;
    }

}
