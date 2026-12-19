package es.studium.videojuegos.modelo;

import es.studium.videojuegos.excepciones.DataValidationException;

public class ValidadorVideojuego {

    private static final int MAXIMO_CARACTERES_TITULO = 100;    // VARCHAR(100) en la tabla
    private static final int MAXIMO_CARACTERES_PLATAFORMA = 50; // VARCHAR(50) en la tabla
    private static final double MAXIMO_PRECIO = 9999.99;        // DECIMAL(6,2) en la tabla

    private ValidadorVideojuego() {
    }

    /** Comprueba que el id sea positivo (los ids de AUTO_INCREMENT empiezan en 1). */
    static void validarID(int id) throws DataValidationException {
        if (id <= 0) {
            throw new DataValidationException("El id debe ser un número positivo (se ha recibido " + id + ").");
        }
    }

    static void validarVideojuego(Videojuego juego) throws DataValidationException {
        if (juego == null) {
            throw new DataValidationException("No se ha recibido ningún videojuego.");
        }

        if (juego.getTitulo() == null || juego.getTitulo().isBlank()) {
            throw new DataValidationException("El título no puede estar vacío.");
        }

        if (juego.getTitulo().length() > MAXIMO_CARACTERES_TITULO) {
            throw new DataValidationException("El título no puede superar los " + MAXIMO_CARACTERES_TITULO
                    + " caracteres (tiene " + juego.getTitulo().length() + ").");
        }

        if (juego.getPlataforma() == null || juego.getPlataforma().isBlank()) {
            throw new DataValidationException("La plataforma no puede estar vacía.");
        }

        if (juego.getPlataforma().length() > MAXIMO_CARACTERES_PLATAFORMA) {
            throw new DataValidationException("La plataforma no puede superar los " + MAXIMO_CARACTERES_PLATAFORMA
                    + " caracteres (tiene " + juego.getPlataforma().length() + ").");
        }

        if (Double.isNaN(juego.getPrecio())) {
            throw new DataValidationException("El precio no es un número válido.");
        }
        if (Double.isInfinite(juego.getPrecio())) {
            throw new DataValidationException("El precio no puede ser infinito.");
        }

        // Ahora mismo acepta el precio 0. Puede haber ofertas o promociones. Si se quiere evitar, se añade el <= y se cambia el mensaje para que sea acorde.
        if (juego.getPrecio() < 0) {
            throw new DataValidationException("El precio no puede ser negativo.");
        }

        if (juego.getPrecio() > MAXIMO_PRECIO) {
            throw new DataValidationException("El precio no puede superar " + MAXIMO_PRECIO + " €.");
        }
    }
}
