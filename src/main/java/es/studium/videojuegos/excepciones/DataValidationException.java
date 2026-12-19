package es.studium.videojuegos.excepciones;

public class DataValidationException extends Exception {
    public DataValidationException(String message) {
        super(message);
    }

    public DataValidationException(String mensaje, Throwable causa){
        super(mensaje, causa);
    }
}
