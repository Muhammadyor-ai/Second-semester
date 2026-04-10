package org.example;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.layout.HBox;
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
        double R = 0.3;
        double G = 0.7;
        double B = 0.5;
        Rectangle rectangle = new Rectangle(200, 200);
        rectangle.setFill(new Color(R, G, B, 1));
        Text textR = new Text("R: " + R);
        Text textG = new Text(" G: " + G);
        Text textB = new Text(" B: " + B);
        textR.setFont(Font.font(10));
        textG.setFont(Font.font(10));
        textB.setFont(Font.font(10));
        String hexCode = String.format("#%02X%02X%02X", (int)(R*255), (int)(G*255), (int)(B*255));
        Text hex = new Text(hexCode);
        hex.setFont(Font.font("", FontWeight.BOLD, 20));
        HBox hbox = new HBox(textR, textG, textB);
        hbox.setAlignment(Pos.CENTER);
        VBox vbox = new VBox(rectangle, hbox, hex);
        vbox.setSpacing(8);
        vbox.setPadding(new Insets(20));
        vbox.setAlignment(Pos.CENTER);
        stage.setTitle("Color Mixer");
        stage.setScene(new Scene(vbox, 800, 600));
        stage.show();
    }
}
