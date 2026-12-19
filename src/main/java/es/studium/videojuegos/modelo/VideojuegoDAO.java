package es.studium.videojuegos.modelo;

import es.studium.videojuegos.excepciones.DAOException;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class VideojuegoDAO {
    List<Videojuego> listarVideojuegos() throws DAOException {
        try (Session session = HibernateUtil.abrirSession()) {
            String consulta = "FROM Videojuego";
            List<Videojuego> listaDeVideojuegos = session.createQuery(consulta, Videojuego.class).list();
            return listaDeVideojuegos;

        } catch (RuntimeException e) {
            throw new DAOException("No se pudo listar el catálogo de videojuegos", e);
        }
    }

    void insertarVideojuego(Videojuego juego) throws DAOException {
        Session session = HibernateUtil.abrirSession();
        Transaction transaction = null;
        try {
            transaction = session.beginTransaction();
            session.persist(juego);
            transaction.commit();
        } catch (RuntimeException e) {
            deshacerTransaction(transaction);
            throw new DAOException("No se pudo insertar el videojuego " + juego.getTitulo(), e);
        } finally {
            session.close();
        }
    }

    Videojuego buscarVideojuegoPorID(int id) throws DAOException {
        try (Session session = HibernateUtil.abrirSession()) {
            Videojuego juegoEncontrado = session.find(Videojuego.class, id);
            return juegoEncontrado;
        } catch (RuntimeException e) {
            throw new DAOException("Error al buscar el videojuego con id: " + id, e);
        }
    }

    boolean actualizarVideojuego(Videojuego juego) throws DAOException {
        if (buscarVideojuegoPorID(juego.getIdVideojuego()) == null) {
            return false;
        }
        Session session = HibernateUtil.abrirSession();
        Transaction transaction = null;
        try {
            transaction = session.beginTransaction();
            session.merge(juego);
            transaction.commit();
            return true;
        } catch (RuntimeException e) {
            deshacerTransaction(transaction);
            throw new DAOException("No se pudo actualizar el videojuego " + juego.getTitulo(), e);
        } finally {
            session.close();
        }
    }

    boolean eliminarVideojuego(int id) throws DAOException {
        Session session = HibernateUtil.abrirSession();
        Transaction transaction = null;
        Videojuego juegoEncontrado = null;
        try {
            transaction = session.beginTransaction();
            juegoEncontrado = session.find(Videojuego.class, id);
            if (juegoEncontrado == null) {
                deshacerTransaction(transaction);
                return false;
            }
            session.remove(juegoEncontrado);
            transaction.commit();
            return true;
        } catch (RuntimeException e) {
            deshacerTransaction(transaction);
            throw new DAOException((juegoEncontrado != null) ? "No se pudo eliminar el videojuego " + juegoEncontrado.getTitulo() : "No se pudo eliminar el videojuego con el ID " + id, e);
        } finally {
            session.close();
        }
    }

    private void deshacerTransaction(Transaction transaction) {
        try {
            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }
        } catch (RuntimeException e) {
            // Si el rollback también falla (por ejemplo, porque se ha caído la conexión), no relanzamos el error:
            // taparía al error original, que es el que de verdad importa y el que ya está lanzando el método que llama.
            // No hace falta hacer nada más: MySQL descarta por sí solo una transacción sin commit al perderse la conexión.
            // Lo dejamos registrado en la salida de errores para poder depurarlo.
            System.err.println("[Internal Error] No se pudo hacer rollback: " + e.getMessage());
        }

    }
}
