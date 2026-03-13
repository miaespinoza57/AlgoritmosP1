package com.example.guisolitario;
/*
Clase que es el area de juego
 */
import com.example.guisolitario.solitaire.SolitaireGame;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
public class AreaGame extends Pane {
    private StackPane winOverlay;//overlay para la winner
    private SolitaireGame game;//logica solitario
    private CartaGUI cartaSeleccionadaGUI = null;
    private int columnaSeleccionada = -1;

    private DrawWasteGUI drawWasteGUI;
    private FoundationGUI foundationGUI;
    private TableauGUI tableauGUI;

    public AreaGame(Tablero app) {
        // imagen del area de juego
        Image fondoImg = new Image(getClass()
                .getResource("/com/example/guisolitario/imagenes/fondo.png")
                .toExternalForm());

        ImageView fondoView = new ImageView(fondoImg);
        // ajusta fondo al tamaño de la ventana
        fondoView.fitWidthProperty().bind(this.widthProperty());
        //fondo se adapte al tamaño de la ventana
        fondoView.fitHeightProperty().bind(this.heightProperty());
        //para no deformar
        fondoView.setPreserveRatio(false);

// agrega fondo al pane
        this.getChildren().add(fondoView);
        //new game
        game = new SolitaireGame();
        game.getDrawPile().setCuantasCartasSeEntregan(1);

        // inicializa componentes graficos
        drawWasteGUI = new DrawWasteGUI(this, game, this::actualizarVista, this::seleccionarWaste);
        foundationGUI = new FoundationGUI(this, game, this::moverAFoundation);
        tableauGUI = new TableauGUI(this);

        // boton back
        Image back = new Image(getClass().getResource(
                "/com/example/guisolitario/imagenes/back.png").toExternalForm());
        ImageView backView = new ImageView(back);
        backView.setFitWidth(100);
        backView.setPreserveRatio(true);
// boton undo (regresa)
        Image undo = new Image(getClass().getResource(
                "/com/example/guisolitario/imagenes/regresa.png").toExternalForm());

        ImageView undoView = new ImageView(undo);
        undoView.setFitWidth(100);
        undoView.setPreserveRatio(true);

        Button btnRegresa = new Button();
        btnRegresa.setGraphic(undoView);
        btnRegresa.setStyle("-fx-background-color: transparent;");
        btnRegresa.setLayoutX(140);   // posición
        btnRegresa.setLayoutY(20);

        btnRegresa.setOnAction(e -> {
            game.undo();
            limpiarSeleccion();
            actualizarVista();
        });

        this.getChildren().add(btnRegresa);
        Button backButton = new Button();
        backButton.setGraphic(backView);
        backButton.setStyle("-fx-background-color: transparent;");
        backButton.setLayoutX(20);
        backButton.setLayoutY(20);
        //regresa al menu
        backButton.setOnAction(e -> app.mostrarMenu());
        this.getChildren().add(backButton);
        actualizarVista();
    }

    private void seleccionarWaste(CartaGUI cartaGUI) {
        limpiarSeleccion();
        cartaSeleccionadaGUI = cartaGUI;
        cartaGUI.setStyle("-fx-border-color: yellow; -fx-border-width: 3;");
    }

    private void moverAFoundation(int indexFoundation) {

        boolean movimiento = false;
// si la carta viene del waste
        if (cartaSeleccionadaGUI == drawWasteGUI.getCartaDescarteGUI()) {
            movimiento = game.moveWasteToFoundation();
        } // si viene del tableau
        else if (columnaSeleccionada != -1) {
            movimiento = game.moveTableauToFoundation(columnaSeleccionada);
        }
// si el movimiento es valido
        if (movimiento) {
            limpiarSeleccion();
            actualizarVista();
            verificarVictoria();
        } else {
            limpiarSeleccion();
        }
    }
//actualiza lo grafico
    private void actualizarVista() {
        drawWasteGUI.actualizar(game);
        foundationGUI.actualizar(game);
        tableauGUI.actualizar(game, this::manejarClick);

        this.requestLayout();
    }
//click de las cartas
    private void manejarClick(int columnaDestino, CartaGUI cartaGUI) {
        // no selecciona cartas boca abajo
        if (cartaGUI.getCarta() != null && !cartaGUI.getCarta().isFaceup()) return;

        if (cartaSeleccionadaGUI == null) {
            columnaSeleccionada = columnaDestino;
            cartaSeleccionadaGUI = cartaGUI;
            cartaGUI.setStyle("-fx-border-color: yellow; -fx-border-width: 3;");
        } else {
            boolean movimiento;
            // mover desde waste
            if (cartaSeleccionadaGUI == drawWasteGUI.getCartaDescarteGUI()) {
                movimiento = game.moveWasteToTableau(columnaDestino);
            } else {// mover dentro del tableau
                movimiento = game.moveTableauToTableau(columnaSeleccionada, columnaDestino);
            }

            if (movimiento) {
                limpiarSeleccion();
                actualizarVista();
                verificarVictoria();
            } else {
                limpiarSeleccion();
            }
        }
    }

    private void limpiarSeleccion() {
        if (cartaSeleccionadaGUI != null) {
            cartaSeleccionadaGUI.setStyle("-fx-background-color: transparent;");
        }
        cartaSeleccionadaGUI = null;
        columnaSeleccionada = -1;
    }
//para ver si gano
    private void verificarVictoria() {
        // revisa que todas las foundations tengan rey
        for (var foundation : game.getFoundations()) {
            if (foundation.estaVacio()) return;
            if (foundation.getUltimaCarta().getValor() != 13) return;
        }
        if (winOverlay != null) return;// para no crearlo otra vez

        // image win
        Image imagenWin = new Image(getClass()
                .getResource("/com/example/guisolitario/imagenes/win.png")
                .toExternalForm());

        ImageView winView = new ImageView(imagenWin);
        winView.setFitWidth(600);
        winView.setPreserveRatio(true);
        Image imagenReplay = new Image(getClass()
                .getResource("/com/example/guisolitario/imagenes/replay.png")
                .toExternalForm());
        // imagen replay
        ImageView replayView = new ImageView(imagenReplay);
        replayView.setFitWidth(120);
        replayView.setPreserveRatio(true);
        // boton replay
        Button replayButton = new Button();
        replayButton.setGraphic(replayView);
        replayButton.setStyle("-fx-background-color: transparent;");
        // reinicia partida
        replayButton.setOnAction(e -> {
            this.getChildren().remove(winOverlay);
            winOverlay = null;
            game = new SolitaireGame();
            game.getDrawPile().setCuantasCartasSeEntregan(1);
            actualizarVista();
        });
        Image imagenExit = new Image(getClass()
                .getResource("/com/example/guisolitario/imagenes/exit.png")
                .toExternalForm());

        ImageView exitView = new ImageView(imagenExit);
        exitView.setFitWidth(120);
        exitView.setPreserveRatio(true);
        Button exitButton = new Button();
        exitButton.setGraphic(exitView);
        exitButton.setStyle("-fx-background-color: transparent;");
        //cierra el programa
        exitButton.setOnAction(e -> System.exit(0));
        // contenedor de botones
        VBox botones = new VBox(20, replayButton, exitButton);
        botones.setAlignment(Pos.CENTER);
        botones.setTranslateY(100);
        // contenido centrado del win
        StackPane contenidoWin = new StackPane(winView, botones);
        contenidoWin.setAlignment(Pos.CENTER);

        // overlay oscuro detrás
        winOverlay = new StackPane(contenidoWin);
        // combina el rojo verde azul para que sea oscuro
        winOverlay.setStyle("-fx-background-color: rgba(0,0,0,0.6);");

        winOverlay.prefWidthProperty().bind(this.widthProperty());
        winOverlay.prefHeightProperty().bind(this.heightProperty());
        // agrega overlay a la pantalla
        this.getChildren().add(winOverlay);
    }
}