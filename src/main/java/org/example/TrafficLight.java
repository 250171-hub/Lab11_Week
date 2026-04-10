package org.example;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import javax.swing.text.Position;

public class TrafficLight extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        Circle circle1 = new Circle(20, Color.RED);
        circle1.setStrokeWidth(2);
        circle1.setStroke(Color.DARKGRAY);
        circle1.setOpacity(1);
        Circle circle2 = new Circle(20, Color.YELLOW);
        circle2.setStrokeWidth(2);
        circle2.setStroke(Color.DARKGRAY);
        circle2.setOpacity(0.3);
        Circle circle3 = new Circle(20, Color.GREEN);
        circle3.setStrokeWidth(2);
        circle3.setStroke(Color.DARKGRAY);
        circle3.setOpacity(0.3);
        Text text = new Text("Stop");
        text.setFont(Font.font("Arial", FontWeight.BOLD , 18));

        VBox vbox = new VBox(circle1, circle2, circle3, text);
        vbox.setSpacing(5);
        vbox.setAlignment(Pos.CENTER);
        vbox.setPadding(new Insets(20));

        Scene  scene =  new Scene(vbox, 200 , 200);

        stage.setScene(scene);
        scene.setFill(Color.DARKGRAY);
        stage.show();
    }

    public static void main(String[] args){
        launch(args);
    }
}
