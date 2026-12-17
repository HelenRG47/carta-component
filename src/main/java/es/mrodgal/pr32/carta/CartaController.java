package es.mrodgal.pr32.carta;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.paint.Color;
import javafx.beans.property.StringProperty;
import javafx.beans.property.ObjectProperty;
import javafx.scene.paint.Paint;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;

public class CartaController {
    @FXML private AnchorPane carta;
    @FXML private Label valor, reverso, marco;
    @FXML private ImageView imagen;
    private Label aviso;
    private boolean movida;
    private final BooleanProperty seleccionada = new SimpleBooleanProperty(this, "seleccionada", false);
    private double origenX, origenY;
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

    public void configurar(String texto, Color color, Image figura) {
        valor.setText(texto);
        valor.setTextFill(color);
        imagen.setImage(figura);
        seleccionar(false);
    }

    public void colores(String fondo, String normal, String seleccion) {
        //colores de la carta
        reverso.setStyle("-fx-background-radius: 8; -fx-font-size: 26px; -fx-background-color: " + fondo + ";");
        borde = "-fx-border-radius: 8; -fx-border-width: 2; -fx-border-color: " + normal + ";";
        resaltado = seleccion;
        actualizarBorde(seleccionada.get());
    }

    public void mostrar(boolean visible) {
        bocaArriba.set(visible);
    }

    public void activar(boolean activa) {
        carta.setDisable(!activa);
        carta.setOpacity(activa ? 1 : 0.65);
    }

    public void ocultar(boolean ocultada) {
        carta.setVisible(ocultada);
        carta.setManaged(ocultada);
    }

    public void setAviso(Label destino) {
        // para configurar los avisos
        aviso = destino;
    }

    public String getValor() {
        return valor.getText();
    }

    private void seleccionar(boolean estado) {
        seleccionada.set(estado);
    }

    private void actualizarBorde(boolean estado) {
        marco.setStyle(estado
                ? "-fx-border-radius: 8; -fx-border-width: 4; -fx-border-color: "
                + resaltado + ";"
                : borde);
    }

    private Runnable accion;
    //sirve al girar una carta
    private boolean giroLibre = true;
    //se indica si se puede girar la carta

    public void alDescubrir(Runnable accion) {
        // lo q pasa si se gira una carta
        giroLibre = false;
        this.accion = accion;
    }

    @FXML private void pulsar(MouseEvent evento) {
        if (movida){
            //si la carta se arrastra no se hace nada
            return;
        }

        if (evento.getClickCount() == 2) {
            if (giroLibre){
                mostrar(reverso.isVisible());
            } else if (reverso.isVisible() && accion != null) {
                mostrar(true);
                seleccionar(false);
                accion.run();
            }
        } else{
            seleccionar(!seleccionada.get());
        }

        if (aviso != null) {
            String nombre;
            if (reverso.isVisible()){
                nombre = "Carta boca abajo";
            } else {
                nombre = getValor();
            }

            if(seleccionada.get()){
                aviso.setText(nombre + " seleccionada");
            } else {
                aviso.setText(nombre + "");
            }
        }
    }

    @FXML private void iniciar(MouseEvent evento) {
        //sirve para el método de arrastrar, q dice en todo momento donde está el ratón
        origenX = evento.getSceneX();
        origenY = evento.getSceneY();
        movida = false;
    }

    @FXML private void arrastrar(MouseEvent evento) {
        if (evento.isStillSincePress()) {
            return;
        }
        movida = true;
        carta.setViewOrder(-1);
        carta.setTranslateX(evento.getSceneX() - origenX);
        carta.setTranslateY(evento.getSceneY() - origenY);
    }

    @FXML private void soltar() {
        carta.setTranslateX(0);
        carta.setTranslateY(0);
        carta.setViewOrder(0);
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