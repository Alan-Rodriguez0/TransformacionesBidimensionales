package com.jeduardsystems.transformacionesbidimensionales;

import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.transform.Scale;
import javafx.stage.Stage;

public class EscalamientoApplication extends Application {

    @Override
    public void start(Stage stage){
        //Dibuja el circulo 1
        Circle circle1 = new Circle(300, 135, 50);

        //Establece el color del circulo 1
        circle1.setFill(Color.GREEN);

        //Establece el grosor de la linea del circulo 2
        circle1.setStrokeWidth(20);

        //Dibuja el circulo 2
        Circle circle2 = new Circle(300, 135, 50);

        //Establece el color del circulo 2
        circle2.setFill(Color.ORANGE);

        //Establece el grosor de la linea del circulo 2
        circle2.setStrokeWidth(30);

        //Crea la transformación de escala
        Scale scale = new Scale();

        //Establece las dimensiones para la transformacion
        scale.setX(1.5);
        scale.setY(2.5);

        //Establece el punto de pivote para la transformacion
        scale.setPivotX(300);
        scale.setPivotY(135);

        //Agrega la transformacion de escala al circulo 1
        circle1.getTransforms().addAll(scale);

        //Crea un objeto de grupo y crea un objeto de escena
        Group root = new Group(circle1, circle2);
        Scene scene = new Scene(root, 600, 300);

        //Establece el titulo de la escena
        stage.setTitle("Escalamiento");

        //Agrega la escena a una ventana
        stage.setScene(scene);

        //Muestra el contenido de la escena
        stage.show();
    }
    public static void main(String args[]){
        launch(args);
    }
    }
