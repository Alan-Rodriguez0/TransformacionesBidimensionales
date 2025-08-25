package com.jeduardsystems.transformacionesbidimensionales;

import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.paint.Color;
import javafx.scene.shape.Polygon;
import javafx.scene.transform.Shear;
import javafx.stage.Stage;

public class SesgadoEjeYApplication extends Application {

    @Override
    public void start(Stage stage) {
        //Dibuja el pentagono 1 agregando sus coordenadas
        Polygon pentagon1 = new Polygon();
        pentagon1.getPoints().addAll(new Double[]{
                200.0, 50.0,
                400.0, 50.0,
                450.0, 150.0,
                400.0, 250.0,
                200.0, 250.0,
        });

        //Establece el color de relleno del pentagono 1 y el color de la linea
        pentagon1.setFill(Color.ORANGE);
        pentagon1.setStroke(Color.BLACK);

        //Dibuja el pentagono 2 agregando sus coordenadas
        Polygon pentagon2 = new Polygon();
        pentagon2.getPoints().addAll(new Double[]{
                200.0, 50.0,
                400.0, 50.0,
                450.0, 150.0,
                400.0, 250.0,
                200.0, 250.0,
        });
        //Establece el color de relleno del pentagono 2 y el color de la linea
        pentagon2.setFill(Color.TRANSPARENT);
        pentagon2.setStroke(Color.BLACK);

        //Crea una transformacion de corte
        Shear shear = new Shear();

        //Establece los puntos pivote
        shear.setPivotX(200);
        shear.setPivotY(250);

        //Establece las dimensiones para el corte
        shear.setX(0.0);
        shear.setY(1);

        //Agrega la transformacion al pentagono 2
        pentagon2.getTransforms().addAll(shear);

        //Crea un objeto de grupo y un objeto de escena
        Group root = new Group(pentagon1, pentagon2);
        Scene scene = new Scene(root, 600, 400);

        //Establece el titulo de la escena
        stage.setTitle("Sesgado en Y");

        //Agrega la escena a una ventana
        stage.setScene(scene);

        //Muestra el contenido de la escena
        stage.show();
    }
    public static void main(String args[]){
        launch(args);
    }
    }
