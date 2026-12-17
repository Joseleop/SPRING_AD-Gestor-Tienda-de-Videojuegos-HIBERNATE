package es.studium.videojuegos.excepciones;

public class DAOException extends Exception {
    public DAOException(String message) {
        super(message);
    }

    /** Error con un mensaje claro + la excepción original que lo provocó. */
    public DAOException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}
