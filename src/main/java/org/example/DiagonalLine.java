package org.example;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import javafx.stage.Stage;

public class DiagonalLine extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        Pane root = new Pane();
        Line line = new Line();
        line.setStroke(Color.GREEN);
        line.setStrokeWidth(3);
        line.endXProperty().bind(root.widthProperty());
        line.endYProperty().bind(root.heightProperty());

        root.getChildren().add(line);

        Scene scene = new Scene(root, 300 , 400);
        stage.setScene(scene);
        stage.show();


    }

    public static void main(String[] args){
        launch(args);
    }
}
