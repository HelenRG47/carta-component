package es.mrodgal.pr32.carta;

import javafx.fxml.FXMLLoader;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.StackPane;
import javafx.beans.property.StringProperty;
import javafx.beans.property.ObjectProperty;
import javafx.scene.paint.Paint;
import javafx.scene.image.Image;
import javafx.beans.property.BooleanProperty;
import javafx.event.Event;
import javafx.event.EventType;

import java.io.IOException;

public class Carta extends StackPane {

    private CartaController controller;
    // Eventos personalizados de la carta
    public static final EventType<Event> CARTA_GIRADA =
            new EventType<>(Event.ANY, "CARTA_GIRADA");

    public static final EventType<Event> SELECCION_CAMBIADA =
            new EventType<>(Event.ANY, "SELECCION_CAMBIADA");

    public Carta() {
        try {
            FXMLLoader loader = new FXMLLoader(
                    Carta.class.getResource("carta.fxml")
            );

            loader.setClassLoader(Carta.class.getClassLoader());

            AnchorPane contenido = loader.load();
            controller = loader.getController();

            getChildren().add(contenido);
            // Evento al girar la carta
            bocaArribaProperty().addListener((obs, anterior, nuevo) -> {
                fireEvent(new Event(CARTA_GIRADA));
            });

            // Evento al cambiar la selección
            seleccionadaProperty().addListener((obs, anterior, nuevo) -> {
                fireEvent(new Event(SELECCION_CAMBIADA));
            });

        } catch (IOException e) {
            throw new RuntimeException("Error al cargar la carta", e);
        }
    }

    // Propiedad observable del texto
    public String getTexto() {
        return textoProperty().get();
    }

    public void setTexto(String texto) {
        textoProperty().set(texto);
    }

    public StringProperty textoProperty() {
        return controller.textoProperty();
    }

    // Propiedad observable del color
    public Paint getColor() {
        return colorProperty().get();
    }

    public void setColor(Paint color) {
        colorProperty().set(color);
    }

    public ObjectProperty<Paint> colorProperty() {
        return controller.colorProperty();
    }

    // Propiedad observable de la imagen
    public Image getImagen() {
        return imagenProperty().get();
    }

    public void setImagen(Image imagen) {
        imagenProperty().set(imagen);
    }

    public ObjectProperty<Image> imagenProperty() {
        return controller.imagenProperty();
    }

    // Propiedad observable boca arriba
    public boolean isBocaArriba() {
        return bocaArribaProperty().get();
    }

    public void setBocaArriba(boolean bocaArriba) {
        bocaArribaProperty().set(bocaArriba);
    }

    public BooleanProperty bocaArribaProperty() {
        return controller.bocaArribaProperty();
    }

    // Propiedad observable seleccionada
    public boolean isSeleccionada() {
        return seleccionadaProperty().get();
    }

    public void setSeleccionada(boolean seleccionada) {
        seleccionadaProperty().set(seleccionada);
    }

    public BooleanProperty seleccionadaProperty() {
        return controller.seleccionadaProperty();
    }

}