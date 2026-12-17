package es.studium.videojuegos.modelo;

import es.studium.videojuegos.excepciones.DAOException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;


public class HibernateUtil {
    private static SessionFactory sessionFactory = null;

    private HibernateUtil() {}

    public static void iniciarFactory() throws DAOException {
        // Si ya está creada, no hacemos nada
        if (sessionFactory != null) {
            return;
        }
        try {
            sessionFactory = new Configuration().configure().buildSessionFactory();
        } catch (Exception e) {
            // Traducimos el error de Hibernate a uno claro, guardando el original como causa
            throw new DAOException("No se pudo iniciar Hibernate. Revisa la conexión con la base de datos.", e);
        }
    }


    static Session abrirSession() throws DAOException {
        if (sessionFactory == null || sessionFactory.isClosed()) {
            throw new DAOException("Hibernate no está iniciado. Llama a iniciarFactory() primero.");
        }
        return sessionFactory.openSession();
    }

    public static void cerrarFactory() {
        if (sessionFactory != null) {
            sessionFactory.close();
        }
    }
}

