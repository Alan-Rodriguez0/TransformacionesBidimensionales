package com.jeduardsystems.transformacionesbidimensionales;

import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.transform.Translate;
import javafx.stage.Stage;

public class TraslacionApplication extends Application {

    @Override
    public void start(Stage stage) {
        //Dibuja el circulo 1, establece su posicion y establece el radio
        Circle circle = new Circle();
        circle.setCenterX(150.0f);
        circle.setCenterY(135.0f);
        circle.setRadius(100.0f);

        //Establece el color del circulo 1 y establece el grosor de la linea
        circle.setFill(Color.SKYBLUE);
        circle.setStrokeWidth(20);

        //Dibuja el circulo 2, establece su posicion y establece el radio
        Circle circle2 = new Circle();
        circle2.setCenterX(150.0f);
        circle2.setCenterY(135.0f);
        circle2.setRadius(100.0f);

        //Establece el color del circulo 2 y establece el grosor de la linea
        circle2.setFill(Color.LIMEGREEN);
        circle2.setStrokeWidth(20);

        //Crea la transformación de la traslacion
        Translate translate = new Translate();

        //Configura las coordenadas X, Y, Z para aplicar la traslacion
        translate.setX(300);
        translate.setY(50);
        translate.setZ(100);

        //Agrega la transformacion al circulo 2
        circle2.getTransforms().addAll(translate);

        //Crea un objeto de grupo y crea un objeto de escena
        Group root = new Group(circle,circle2);
        Scene scene = new Scene(root, 600, 300);

        //Establece el titulo de la escena
        stage.setTitle("Translacion");

        //Agrega la escena a una ventana
        stage.setScene(scene);

        //Muestra el contenido de la escena
        stage.show();
    }
    public static void main(String args[]){
        launch(args);
    }
    }
