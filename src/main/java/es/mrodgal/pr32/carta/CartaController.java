package es.mrodgal.pr32.carta;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.beans.property.StringProperty;
import javafx.beans.property.ObjectProperty;
import javafx.scene.paint.Paint;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;

public class CartaController {
    @FXML private Label valor, reverso, marco;
    @FXML private ImageView imagen;
    private final BooleanProperty seleccionada = new SimpleBooleanProperty(this, "seleccionada", false);
    private String borde;
    private String resaltado;
    private final BooleanProperty bocaArriba = new SimpleBooleanProperty(this, "bocaArriba", false);

    @FXML
    private void initialize() {
        borde = marco.getStyle();
        resaltado = marco.getTextFill().toString().replace("0x", "#");

        reverso.visibleProperty().bind(bocaArriba.not());
        valor.visibleProperty().bind(bocaArriba);
        imagen.visibleProperty().bind(bocaArriba);

        seleccionada.addListener((observable, anterior, nuevo) -> {
            actualizarBorde(nuevo);
        });

        // Ajustar el texto cuando cambia la imagen
        imagen.imageProperty().addListener((obs, anterior, nueva) -> {
            if (nueva == null) {
                valor.setPrefHeight(100);
            } else {
                valor.setPrefHeight(42);
            }
        });
    }

    // Cambiar el borde al seleccionar la carta
    private void actualizarBorde(boolean estado) {
        marco.setStyle(estado
                ? "-fx-border-radius: 8; -fx-border-width: 4; -fx-border-color: "
                + resaltado + ";"
                : borde);
    }

    // Controlar los clics sobre la carta
    @FXML
    private void pulsar(MouseEvent evento) {
        if (evento.getClickCount() == 2) {
            bocaArriba.set(!bocaArriba.get());
        } else {
            seleccionada.set(!seleccionada.get());
        }
    }

    public StringProperty textoProperty() {
        return valor.textProperty();
    }

    // Color del texto de la carta
    public ObjectProperty<Paint> colorProperty() {
        return valor.textFillProperty();
    }

    // Imagen de la carta
    public ObjectProperty<Image> imagenProperty() {
        return imagen.imageProperty();
    }

    // Estado de la carta
    public BooleanProperty bocaArribaProperty() {
        return bocaArriba;
    }

    // Estado de selección
    public BooleanProperty seleccionadaProperty() {
        return seleccionada;
    }
}