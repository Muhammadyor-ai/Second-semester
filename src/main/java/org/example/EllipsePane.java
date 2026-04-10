package org.example;

import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Ellipse;

public class EllipsePane extends Pane {
    public EllipsePane() {paintEllipse();}
    @Override
    public void setWidth(double width) {
        super.setWidth(width);
        paintEllipse();
    }
    @Override
    public void setHeight(double height) {
        super.setHeight(height);
        paintEllipse();
    }

    private void paintEllipse() {
        getChildren().clear();
        double width = getWidth();
        double height = getHeight();
        for (int i = 0; i < 16; i++) {

            Ellipse ellipse = new Ellipse();
            ellipse.setCenterX(width / 2);
            ellipse.setCenterY(height / 2);
            ellipse.setRadiusX(width / 2 - 50);
            ellipse.setRadiusY(height / 2 - 50);
            ellipse.setFill(Color.WHITE);
            ellipse.setStroke(Color.color(Math.random(), Math.random(), Math.random()));
            ellipse.setRotate(i * 180.0 / 16);

            getChildren().add(ellipse);
        }
    }
}
