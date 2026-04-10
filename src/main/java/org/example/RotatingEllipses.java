package org.example;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Ellipse;
import javafx.stage.Stage;

public class RotatingEllipses extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        EllipsePane ellipse = new EllipsePane();
        Scene scene = new Scene( ellipse, 500 , 500);
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args){
        launch(args);
    }
}
class EllipsePane extends Pane {
    @Override
    public void setWidth(double x){
        super.setWidth(x);
        paintEllipses();
    }
    @Override
    public void setHeight(double y){
        super.setHeight(y);
        paintEllipses();
    }
    public void paintEllipses(){
        getChildren().clear();
        double centerX = getWidth()/2;
        double centerY = getHeight()/2;
        double radiusX = getWidth()/2-50;
        double radiusY = getHeight()/2-50;


        for(int i = 0; i < 16; i++){
           Ellipse ellipse = new Ellipse();
           ellipse.setCenterX(centerX);
           ellipse.setCenterY(centerY);
           ellipse.setRadiusX(radiusX);
           ellipse.setRadiusY(radiusY);
           ellipse.setFill(Color.WHITE);
           ellipse.setStroke(Color.color(Math.random(), Math.random(), Math.random()));
           ellipse.setRotate(i * 180/16.0);
           getChildren().add(ellipse);
        }
    }
}
