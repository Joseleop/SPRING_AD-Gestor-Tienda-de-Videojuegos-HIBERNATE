package es.studium.videojuegos.modelo;

import es.studium.videojuegos.excepciones.DAOException;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class VideojuegoDAO {
    List<Videojuego> listarVideojuegos() throws DAOException {
        Session session = HibernateUtil.abrirSession();
        String consulta = "FROM Videojuego";
        List<Videojuego> listaDeVideojuegos = session.createQuery(consulta, Videojuego.class).list();
        session.close();
        return listaDeVideojuegos;
    }

    void insertarVideojuego(Videojuego juego) throws DAOException {
        Session session = HibernateUtil.abrirSession();
        Transaction transaction = session.beginTransaction();
        session.persist(juego);
        transaction.commit();
        session.close();

    }

    Videojuego buscarVideojuegoPorID(int id) throws DAOException{
        Session session = HibernateUtil.abrirSession();
        Videojuego juegoEncontrado = session.find(Videojuego.class, id);
        session.close();
        return juegoEncontrado;
    }

    boolean actualizarVideojuego(Videojuego juego) throws DAOException{
        if (buscarVideojuegoPorID(juego.getIdVideojuego()) == null){
            return false;
        }
        Session session = HibernateUtil.abrirSession();
        Transaction transaction = session.beginTransaction();
        session.merge(juego);
        transaction.commit();
        session.close();
        return true;
    }

    boolean eliminarVideojuego(int id) throws DAOException{
        Session session = HibernateUtil.abrirSession();
        Transaction transaction = session.beginTransaction();
        Videojuego juegoEncontrado = session.find(Videojuego.class, id);
        if (juegoEncontrado == null){
            session.close();
            return false;
        }
        session.remove(juegoEncontrado);
        transaction.commit();
        session.close();
        return true;
    }
}
