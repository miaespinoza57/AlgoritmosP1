/*
* Clase ejecutable, tambien es la portada del juego
** Autor:Mia Montserrat Espinoza Rosales
 * Fecha: 11/02/2026
* */
package com.example.guisolitario;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class Tablero extends Application {
private  Stage stage;
    @Override
    public void start(Stage stage) {
        this.stage = stage;
        stage.setTitle("Solitario");
        stage.setResizable(false); // evita cambiar tamaño
        mostrarMenu();
        stage.show();
        stage.centerOnScreen();
    }
// muestra los dos botones que es el play,exit y la pantalla de fondo del solitario
    void mostrarMenu() {
//imagen play
        Image play = new Image(getClass().getResource(
                "/com/example/guisolitario/imagenes/play.png").toExternalForm());
//imagen exit
        Image exit = new Image(getClass().getResource(
                "/com/example/guisolitario/imagenes/exit.png").toExternalForm());

        ImageView playView = new ImageView(play);
        ImageView exitView = new ImageView(exit);
// tamaño del boton play
        playView.setFitWidth(150);
        playView.setPreserveRatio(true);
// tamaño del boton exit
        exitView.setFitWidth(150);
        exitView.setPreserveRatio(true);
// crea los botones
        Button playButton = new Button();
        playButton.setGraphic(playView);

        Button exitButton = new Button();
        exitButton.setGraphic(exitView);

        // fondo transparente para que solo se vea la imagen
        playButton.setStyle("-fx-background-color: transparent; -fx-padding: 0;");
        exitButton.setStyle("-fx-background-color: transparent; -fx-padding: 0;");
// sombra para hover
        DropShadow shadow = new DropShadow();
        shadow.setColor(Color.BLACK);
        shadow.setRadius(20);
//efecto para resaltar el boton
        playButton.setOnMouseEntered(e -> {
            playButton.setScaleX(1.1);
            playButton.setScaleY(1.1);
            playButton.setEffect(shadow);
        });
        // efecto cuando el mouse sale de play, un tamaño normal
        playButton.setOnMouseExited(e -> {
            playButton.setScaleX(1);
            playButton.setScaleY(1);
            playButton.setEffect(null);
        });
        // efecto cuando el mouse entra en exit
        exitButton.setOnMouseEntered(e -> {
            exitButton.setScaleX(1.1);
            exitButton.setScaleY(1.1);
            exitButton.setEffect(shadow);
        });
// efecto cuando el mouse sale de exit
        exitButton.setOnMouseExited(e -> {
            exitButton.setScaleX(1);
            exitButton.setScaleY(1);
            exitButton.setEffect(null);
        });
//el boton play muestra el area de juego
        playButton.setOnAction(e -> mostrarJuego());
        exitButton.setOnAction(e -> stage.close());
// contenedor verticar paar los botonespara que
        VBox menu = new VBox(30, playButton, exitButton);
        menu.setAlignment(Pos.CENTER);
        menu.setMaxWidth(Double.MAX_VALUE); // Se expande horizontalmente
        menu.setMaxHeight(Double.MAX_VALUE);
        StackPane root = new StackPane(menu);

        Scene scene = new Scene(root, 1380, 700);
        // portada con el css
        scene.getStylesheets().add(getClass().getResource("/com/example/guisolitario/estilos.css").toExternalForm());
        stage.setScene(scene);
    }
    // metodo que cambia a la pantalla del juego
    private void mostrarJuego() {
        AreaGame game = new AreaGame(this);
        Scene gameScene = new Scene(game, stage.getWidth(), stage.getHeight());
        stage.setScene(gameScene);
    }

}
