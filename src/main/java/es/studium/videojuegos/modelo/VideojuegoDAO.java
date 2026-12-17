package es.studium.videojuegos.modelo;

import es.studium.videojuegos.excepciones.DAOException;
import org.hibernate.Session;

import java.util.List;

public class VideojuegoDAO {
    public List<Videojuego> listarVideojuegos() throws DAOException {
        Session session = HibernateUtil.abrirSession();
        String consulta = "FROM Videojuego";
        List<Videojuego> listaDeVideojuegos = session.createQuery(consulta, Videojuego.class).list();
        session.close();
        return listaDeVideojuegos;
    }
}
