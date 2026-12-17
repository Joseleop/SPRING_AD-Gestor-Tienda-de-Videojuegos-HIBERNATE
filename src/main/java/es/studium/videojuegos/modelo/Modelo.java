package es.studium.videojuegos.modelo;

import es.studium.videojuegos.excepciones.DatosException;

import java.util.List;

public class Modelo {
    private final VideojuegoDAO videojuegoDAO;

    public Modelo() throws DatosException {
        HibernateUtil.iniciarFactory();
        this.videojuegoDAO = new VideojuegoDAO();
        // [CLAUDE] QUITADO: HibernateUtil.cerrarFactory();
        // Cerraba Hibernate justo después de abrirlo, y listarVideojuegos() fallaba.
        // Ahora se cierra al final del programa con el método cerrar() de abajo.
    }

    public List<Videojuego> listarVideojuegos() throws DatosException {
        return videojuegoDAO.listarVideojuegos();
    }

    // [CLAUDE] AÑADIDO: cierra Hibernate (la SessionFactory) y libera las conexiones.
    // Se llama UNA vez, al terminar el programa. Ahora lo llama Main;
    // más adelante lo llamará el controlador al salir / cerrar la ventana.
    public void cerrar() {
        HibernateUtil.cerrarFactory();
    }
}
