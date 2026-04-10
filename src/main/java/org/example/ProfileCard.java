package org.example;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;
import javafx.scene.control.Label;
import javafx.scene.text.Font;
import java.awt.*;
import javafx.scene.Node;
public class ProfileCard extends Application {
    @Override
    public void start(Stage stage) throws Exception{
        BorderPane borderPane = new BorderPane();

        HBox hbox = new HBox();
        hbox.setPadding(new Insets(12));
        Label label = new Label("Baxadir");
        hbox.setStyle("-fx-background-color: #2C3E50;");
        label.setFont(Font.font("Arial", FontWeight.BOLD, 20));

        hbox.getChildren().add(label);

        GridPane gridPane = new GridPane();
        gridPane.setHgap(10);
        gridPane.setVgap(10);
        gridPane.setPadding(new Insets(20));

        gridPane.add(new Label("Department"), 0 , 0);
        gridPane.add(new Label("CS2021"), 1 , 0);

        gridPane.add(new Label("YEAR"), 0 , 1);
        gridPane.add(new Label("2021"), 1 , 1);

        gridPane.add(new Label("GPA"), 0 , 2);
        gridPane.add(new Label("3.5"), 1 , 2);

        Label label2 = new Label("New Uzbekistan University");
        label2.setPadding(new Insets(8));
        label2.setStyle("-fx-background-color: #ECF0F1");
        label2.setStyle("-fx-font-size: 13");
        label2.setAlignment(Pos.CENTER);

        borderPane.setTop(hbox);
        borderPane.setCenter(gridPane);
        borderPane.setBottom(label2);



        Scene scene = new Scene(borderPane, 400 , 250);
        stage.setScene(scene);
        stage.setTitle("ProfileCard");
        stage.show();
    }

    public static void main(String[] args){ launch(args);}
}
