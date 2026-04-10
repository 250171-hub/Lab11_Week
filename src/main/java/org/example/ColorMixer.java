package org.example;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;
public class ColorMixer extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        double R = 0.7;
        double G = 0.3;
        double B = 0.1;

        Color color = new Color(R, G , B , 1);

        Rectangle rectangle = new Rectangle(200, 200, color);

        Text text = new Text("R:0.xx\nG:0.xx\nB:0.xx");
        text.setFont(Font.font(12));
        Text text2 = new Text("#3FA&CC");
        text2.setFont(Font.font("Bold", FontWeight.BOLD, 12));

        VBox vBox= new VBox(rectangle, text, text2);
        vBox.setSpacing(8);
        vBox.setPadding(new Insets(20));
        vBox.setAlignment(Pos.CENTER);


        Scene scene =  new Scene(vBox, 300 , 320);
        stage.setScene(scene);
        stage.setTitle("ColorMixer");
        stage.show();
    }
    public static void main(String[] args){
        launch(args);
    }
}
