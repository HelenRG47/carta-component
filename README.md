# Carta - Componente personalizado JavaFX

## Descripción

Carta es un componente visual de JavaFX 25
basado en la práctica 3.1.

Permite personalizar el texto, el color y la imagen de una carta, seleccionarla, girarla y deshabilitarla.

Se puede utilizar en otros proyectos mediante un archivo JAR
e importar en Scene Builder.

## Estados visuales de la carta

### Reverso
Estado inicial de la carta, con su contenido oculto.

![Reverso](capturas/reverso.png)

### Anverso
Muestra el contenido de la carta.

![Anverso](capturas/anverso.png)

### Seleccionada
Se resalta el borde de la carta en amarillo.

![Seleccionada](capturas/seleccionada.png)

### Desactivada
La carta aparece con menor opacidad y no permite
interacciones del usuario.

![Desactivada](capturas/desactivada.png)

## Instalación e integración

### 1. Descargar la librería

1. Acceder al apartado Releases de este repositorio.
2. Buscar la versión v1.0.0.
3. Descargar el archivo `carta-component-1.0.0.jar`.

### 2. Integración en un proyecto Gradle

1. Crear un proyecto JavaFX con Gradle.
2. Crear una carpeta llamada `libs` en la raíz del proyecto.
3. Copiar el archivo JAR descargado dentro de esa carpeta.
4. Añadir la siguiente dependencia en `build.gradle.kts`:

```kotlin
dependencies {
    implementation(files("libs/carta-component-1.0.0.jar"))
}
```

5. Sincronizar Gradle para aplicar los cambios.

El proyecto debe tener configurados los módulos
`javafx.controls` y `javafx.fxml`.

### 3. Importación en Scene Builder

1. Abrir Scene Builder.
2. Pulsar el engranaje del apartado Library.
3. Seleccionar JAR/FXML Manager.
4. Pulsar Add Library/FXML from file system.
5. Seleccionar el archivo `carta-component-1.0.0.jar`.
6. Marcar el componente Carta y pulsar Import Component.
7. Buscar el componente en la categoría Custom.
8. Arrastrar la carta al lienzo.
9. Modificar sus propiedades desde el panel Inspector.

Si el componente no aparece después de importarlo,
cerrar y volver a abrir Scene Builder.

## Manual de uso

### Propiedades configurables

| Propiedad | Tipo | Valor por defecto | Descripción |
|---|---|---|---|
| texto | String | A ♥ | Texto que aparece en la carta. |
| color | Paint | FIREBRICK | Color del texto. |
| imagen | Image | null | Imagen que se muestra en la carta. |
| bocaArriba | boolean | false | Indica si se muestra el anverso. |
| seleccionada | boolean | false | Indica si la carta está seleccionada. |
| disable | boolean | false | Permite deshabilitar la carta. |

Las propiedades se pueden modificar desde el Inspector de
Scene Builder o mediante los métodos getters y setters de Java.

### Eventos personalizados

| Evento | Descripción |
|---|---|
| CARTA_GIRADA | Se dispara cuando la carta cambia de cara. |
| SELECCION_CAMBIADA | Se dispara cuando cambia el estado de selección. |

### Interacciones con el ratón

- **Un clic:** selecciona o deselecciona la carta.
- **Doble clic:** gira la carta.

### Ejemplo de uso en Java

Para crear una carta desde Java se deben importar las siguientes clases:

```java
import es.mrodgal.pr32.carta.Carta;
import javafx.scene.paint.Color;
```

Dentro de un método de una aplicación JavaFX podemos crear
y personalizar una carta de la siguiente manera:

```java
Carta carta = new Carta();

carta.setTexto("K ♠");
carta.setColor(Color.BLACK);
carta.setBocaArriba(true);
carta.setSeleccionada(false);
```

También podemos capturar sus eventos personalizados:

```java
carta.addEventHandler(Carta.CARTA_GIRADA, evento -> {
    System.out.println("La carta se ha girado");
});

carta.addEventHandler(Carta.SELECCION_CAMBIADA, evento -> {
    System.out.println("Ha cambiado la selección");
});
```

### Ejemplo de uso en FXML

También se puede utilizar el componente directamente desde
un archivo FXML.

```xml
<?xml version="1.0" encoding="UTF-8"?>

<?import es.mrodgal.pr32.carta.Carta?>
<?import javafx.scene.layout.AnchorPane?>

<AnchorPane xmlns:fx="http://javafx.com/fxml/1"
            prefWidth="300" prefHeight="300">

    <Carta fx:id="miCarta"
           texto="K ♠"
           color="BLACK"
           bocaArriba="true"
           seleccionada="false"
           layoutX="100"
           layoutY="100"/>

</AnchorPane>
```

Este ejemplo muestra una carta boca arriba con el texto
K de picas en color negro.

## Guía de contribución

Si quieres mejorar el componente Carta o añadir nuevas
funcionalidades, puedes seguir estos pasos:

1. Hacer un fork del repositorio.
2. Clonar el proyecto en tu equipo.
3. Crear una nueva rama para realizar los cambios.
4. Mantener la estructura de paquetes del proyecto.
5. Realizar las modificaciones necesarias.
6. Ejecutar las pruebas con JUnit 5 y TestFX.
7. Actualizar la documentación si es necesario.
8. Enviar una Pull Request explicando los cambios realizados.

### Posibles mejoras

- Añadir nuevos diseños para el reverso de las cartas.
- Incorporar animaciones al girar la carta.

Se recomienda mantener las propiedades observables y los
eventos existentes para garantizar la compatibilidad con
otros proyectos.

## Autor

- Elena Rodríguez
- Desarrollo de Interfaces
- Práctica 3.2