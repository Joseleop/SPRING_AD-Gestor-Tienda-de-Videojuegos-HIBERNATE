package es.studium.videojuegos.excepciones;

public class DatosException extends Exception {
    public DatosException(String message) {
        super(message);
    }

    /** Error con un mensaje claro + la excepción original que lo provocó. */
    public DatosException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}
