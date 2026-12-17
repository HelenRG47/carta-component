package es.mrodgal.pr32.carta;

import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.testfx.framework.junit5.ApplicationExtension;
import org.testfx.framework.junit5.Start;
import javafx.scene.paint.Color;
import org.testfx.api.FxRobot;
import java.util.concurrent.atomic.AtomicInteger;
import javafx.scene.image.WritableImage;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(ApplicationExtension.class)
public class CartaTest {

    private Carta carta;

    @Start
    public void start(Stage stage) {
        carta = new Carta();
        carta.setMaxSize(74, 100);

        StackPane root = new StackPane(carta);
        Scene scene = new Scene(root, 300, 300);

        stage.setScene(scene);
        stage.show();
    }

    // Comprobar el estado inicial de la carta
    @Test
    public void testEstadoInicial() {
        assertFalse(carta.isBocaArriba());
        assertFalse(carta.isSeleccionada());
        assertFalse(carta.isDisabled());
    }

    // Comprobar que cambia el texto
    @Test
    public void testCambiarTexto(FxRobot robot) {
        robot.interact(() -> carta.setTexto("7 ♠"));
        assertEquals("7 ♠", carta.getTexto());
    }

    // Comprobar que cambia el color
    @Test
    public void testCambiarColor(FxRobot robot) {
        robot.interact(() -> carta.setColor(Color.BLUE));
        assertEquals(Color.BLUE, carta.getColor());
    }

    // Comprobar que se puede girar
    @Test
    public void testGirarCarta(FxRobot robot) {
        robot.interact(() -> carta.setBocaArriba(true));
        assertTrue(carta.isBocaArriba());

        robot.interact(() -> carta.setBocaArriba(false));
        assertFalse(carta.isBocaArriba());
    }

    // Comprobar la selección
    @Test
    public void testSeleccionarCarta(FxRobot robot) {
        robot.interact(() -> carta.setSeleccionada(true));
        assertTrue(carta.isSeleccionada());

        robot.interact(() -> carta.setSeleccionada(false));
        assertFalse(carta.isSeleccionada());
    }

    // Comprobar que se puede deshabilitar
    @Test
    public void testDeshabilitarCarta(FxRobot robot) {
        robot.interact(() -> carta.setDisable(true));
        assertTrue(carta.isDisabled());
    }

    // Comprobar que un clic selecciona la carta
    @Test
    public void testClickSeleccionar(FxRobot robot) {
        robot.clickOn(carta);
        assertTrue(carta.isSeleccionada());
    }

    // Comprobar que un doble clic gira la carta
    @Test
    public void testDobleClickGirar(FxRobot robot) {
        robot.doubleClickOn(carta);
        assertTrue(carta.isBocaArriba());
    }

    // Comprobar que una carta deshabilitada no responde
    @Test
    public void testCartaDeshabilitada(FxRobot robot) {
        robot.interact(() -> carta.setDisable(true));

        robot.clickOn(carta);

        assertFalse(carta.isSeleccionada());
        assertFalse(carta.isBocaArriba());
    }

    // Comprobar que se dispara el evento al girar
    @Test
    public void testEventoGirada(FxRobot robot) {
        AtomicInteger contador = new AtomicInteger(0);

        robot.interact(() -> {
            carta.addEventHandler(Carta.CARTA_GIRADA, evento -> {
                contador.incrementAndGet();
            });
        });

        robot.doubleClickOn(carta);

        assertEquals(1, contador.get());
    }

    // Comprobar que se dispara el evento al seleccionar
    @Test
    public void testEventoSeleccion(FxRobot robot) {
        AtomicInteger contador = new AtomicInteger(0);

        robot.interact(() -> {
            carta.addEventHandler(Carta.SELECCION_CAMBIADA, evento -> {
                contador.incrementAndGet();
            });
        });

        robot.clickOn(carta);

        assertEquals(1, contador.get());
    }

    // Comprobar el texto y color iniciales
    @Test
    public void testValoresIniciales() {
        assertEquals("A ♥", carta.getTexto());
        assertEquals(Color.FIREBRICK, carta.getColor());
        assertNull(carta.getImagen());
    }

    // Comprobar que se puede añadir y quitar una imagen
    @Test
    public void testCambiarImagen(FxRobot robot) {
        robot.interact(() -> {
            WritableImage imagen = new WritableImage(40, 40);

            carta.setImagen(imagen);
            assertSame(imagen, carta.getImagen());

            carta.setImagen(null);
            assertNull(carta.getImagen());
        });
    }

    // Comprobar que la propiedad observable detecta cambios
    @Test
    public void testPropiedadObservable(FxRobot robot) {
        AtomicInteger contador = new AtomicInteger(0);

        robot.interact(() -> {
            carta.textoProperty().addListener((obs, anterior, nuevo) -> {
                contador.incrementAndGet();
            });

            carta.setTexto("K ♠");
        });

        assertEquals(1, contador.get());
        assertEquals("K ♠", carta.textoProperty().get());
    }
}