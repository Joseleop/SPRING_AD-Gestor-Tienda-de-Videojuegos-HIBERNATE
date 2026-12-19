package es.studium.videojuegos.modelo;

import es.studium.videojuegos.excepciones.DAOException;
import es.studium.videojuegos.excepciones.DataValidationException;

import java.util.List;

public class Modelo {
    private final VideojuegoDAO videojuegoDAO;

    public Modelo() throws DAOException {
        HibernateUtil.iniciarFactory();
        this.videojuegoDAO = new VideojuegoDAO();
        // [CLAUDE] QUITADO: HibernateUtil.cerrarFactory();
        // Cerraba Hibernate justo después de abrirlo, y listarVideojuegos() fallaba.
        // Ahora se cierra al final del programa con el método cerrar() de abajo.
    }

    public List<Videojuego> listarVideojuegos() throws DAOException {
        return videojuegoDAO.listarVideojuegos();
    }

    public void insertarVideojuego(Videojuego juego) throws DAOException, DataValidationException {
        ValidadorVideojuego.validarVideojuego(juego);
        videojuegoDAO.insertarVideojuego(juego);
    }

    public Videojuego buscarVideojuegoPorID(int id) throws DAOException, DataValidationException {
        ValidadorVideojuego.validarID(id);
        return videojuegoDAO.buscarVideojuegoPorID(id);
    }

    public boolean actualizarVideojuego(Videojuego juego) throws DAOException, DataValidationException {
        ValidadorVideojuego.validarVideojuego(juego);
        ValidadorVideojuego.validarID(juego.getIdVideojuego());
        return videojuegoDAO.actualizarVideojuego(juego);
    }

    public boolean eliminarVideojuego(int id) throws DAOException, DataValidationException {
        ValidadorVideojuego.validarID(id);
        return videojuegoDAO.eliminarVideojuego(id);
    }

    // [CLAUDE] AÑADIDO: cierra Hibernate (la SessionFactory) y libera las conexiones.
    // Se llama UNA vez, al terminar el programa. Ahora lo llama Main;
    // más adelante lo llamará el controlador al salir / cerrar la ventana.
    public void cerrar() {
        HibernateUtil.cerrarFactory();
    }
}
