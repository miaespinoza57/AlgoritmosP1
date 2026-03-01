package com.example.guisolitario;
/*
Representa una sola cartagui
 */
import com.example.guisolitario.DeckOfCards.Carta;
import com.example.guisolitario.DeckOfCards.Palo;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import java.util.HashMap;
public class CartaGUI extends Button {
    // carta del modelo logico
    private Carta carta;
    //para no repetir imagenes
    private static final HashMap<String, Image> cacheImagenes = new HashMap<>();
    public CartaGUI(Carta carta) {
        this.carta = carta;
        String nombreImagen;
//para la carta volteada sera null
        if (carta == null || !carta.isFaceup()) {
            nombreImagen = "CartaVolteada.png";
        } else { // construye nombre segun valor y palo
            nombreImagen = carta.getValor() + convertirPalo(carta.getPalo()) + ".png";
        }
        //ruta completa
        String ruta = "/com/example/guisolitario/imagenes/" + nombreImagen;
//uso del computeIfAbsent
        Image imagen = obtenerImagen(ruta);
        ImageView vista = new ImageView(imagen);
        vista.setFitWidth(100);
        vista.setPreserveRatio(true);
// coloca imagen en el boton
        setGraphic(vista);
        setStyle("-fx-background-color: transparent;");
    }
    private Image obtenerImagen(String ruta) {
        //computeIfAbsent es para crear la clave si no existe en el Map
        return cacheImagenes.computeIfAbsent(ruta, r ->
                new Image(getClass().getResource(r).toExternalForm())
        );// asi yan o consuma más RAM antes era más lento
    }
    // convierte el palo a texto para la imagen
    private String convertirPalo(Palo palo) {
        return switch (palo) {
            case CORAZON -> "Corazones";
            case PICA -> "Picas";
            case TREBOL -> "Treboles";
            case DIAMANTE -> "Diamantes";
        };
    }
    // devuelve la carta actual
    public Carta getCarta() {
        return carta;
    }
    public void actualizarCarta(Carta nuevaCarta) {
        this.carta = nuevaCarta;
        String nombreImagen;
        if (carta == null || !carta.isFaceup()) {
            nombreImagen = "CartaVolteada.png";
        } else {
            nombreImagen = carta.getValor() + convertirPalo(carta.getPalo()) + ".png";
        }
        String ruta = "/com/example/guisolitario/imagenes/" + nombreImagen;
        // obtiene imagen actualizada
        Image imagen = obtenerImagen(ruta);
        // cambia imagen del boton
        ((ImageView)getGraphic()).setImage(imagen);
    }

}

