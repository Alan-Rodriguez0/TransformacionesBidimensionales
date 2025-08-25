package com.jeduardsystems.transformacionesbidimensionales;

import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.paint.Color;
import javafx.scene.shape.Polygon;
import javafx.scene.transform.Shear;
import javafx.stage.Stage;

public class SesgadoEjeXApplication extends Application {

    @Override
    public void start(Stage stage) {
        //Dibuja el hexagono 1 agregando sus coordenadas
        Polygon hexagon1 = new Polygon();
        hexagon1.getPoints().addAll(new Double[]{
                200.0, 50.0,
                400.0, 50.0,
                450.0, 150.0,
                400.0, 250.0,
                200.0, 250.0,
                150.0, 150.0,
        });
        //Establece el color de relleno del hexágono 1 y el color de la linea
        hexagon1.setFill(Color.GREEN);
        hexagon1.setStroke(Color.BLACK);

        //Dibuja el hexagono 2 agregando sus coordenadas
        Polygon hexagon2 = new Polygon();
        hexagon2.getPoints().addAll(new Double[]{
                200.0, 50.0,
                400.0, 50.0,
                450.0, 150.0,
                400.0, 250.0,
                200.0, 250.0,
                150.0, 150.0,
        });
        //Establece el color de relleno del hexágono 2 y el color de la linea
        hexagon2.setFill(Color.TRANSPARENT);
        hexagon2.setStroke(Color.BLACK);

        //Crea una transformacion de corte
        Shear shear = new Shear();

        //Establece los puntos pivote
        shear.setPivotX(200);
        shear.setPivotY(250);

        //Establece las dimensiones para el corte
        shear.setX(0.5);
        shear.setY(0.0);

        //Agrega la transformacion al hexagono 2
        hexagon2.getTransforms().addAll(shear);

        //Crea un objeto de grupo y un objeto de escena
        Group root = new Group(hexagon1, hexagon2);
        Scene scene = new Scene(root, 600, 300);

        //Establece el titulo de la escena
        stage.setTitle("Sesgado en X");

        //Agrega la escena a una ventana
        stage.setScene(scene);

        //Muestra el contenido de la escena
        stage.show();
    }
    public static void main(String[] args){
        launch(args);
    }
    }
