package com.jeduardsystems.transformacionesbidimensionales;

import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.transform.Rotate;
import javafx.stage.Stage;

public class RotacionApplication extends Application {

@Override
public void start(Stage stage) {
    //Dibuja el rectangulo 1, establece su color y establece el color de la linea
    Rectangle rectangle1 = new Rectangle(150, 75, 200, 150);
    rectangle1.setFill(Color.RED);
    rectangle1.setStroke(Color.BLACK);

    //Dibuja el rectangulo 2, establece su color y establece el color de la linea
    Rectangle rectangle2 = new Rectangle(150, 75, 200, 150);
    rectangle2.setFill(Color.YELLOW);
    rectangle2.setStroke(Color.BLACK);

    //crea la transformacion de rotacion
    Rotate rotate = new Rotate();

    //Establece el angulo para la rotacion
    rotate.setAngle(280);

    //Establece los puntos de pivote para la rotacion
    rotate.setPivotX(150);
    rotate.setPivotY(225);

    //Agrega la transformacon al rectangulo 2
    rectangle2.getTransforms().addAll(rotate);

    //Crea un objeto de grupo y crea un objeto de escena
    Group root = new Group(rectangle1, rectangle2);
    Scene scene = new Scene(root, 600, 400);

    //Establece el titulo de la escena
    stage.setTitle("Rotacion");

    //Agrega la escena a una ventana
    stage.setScene(scene);

    //Muestra el contenido de la escena
    stage.show();
}
public static void main(String args[]){
    launch(args);
}
}
