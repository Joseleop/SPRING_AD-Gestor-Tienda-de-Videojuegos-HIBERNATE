package es.studium.videojuegos.modelo;

import es.studium.videojuegos.excepciones.DatosException;
import org.hibernate.Session;

import java.util.List;

public class VideojuegoDAO {
    public List<Videojuego> listarVideojuegos() throws DatosException {
        Session session = HibernateUtil.abrirSession();
        String consulta = "FROM Videojuego";
        List<Videojuego> listaDeVideojuegos = session.createQuery(consulta, Videojuego.class).list();
        session.close();
        return listaDeVideojuegos;
    }
}
