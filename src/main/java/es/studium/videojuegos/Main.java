package es.studium.videojuegos;

import es.studium.videojuegos.excepciones.DAOException;
import es.studium.videojuegos.modelo.Modelo;
import es.studium.videojuegos.modelo.Videojuego;

public class Main {
    static void main() throws DAOException {
        /*
        try {
            Vista vista = new Vista();
            Modelo modelo = new Modelo();

            new Controlador(vista, modelo);

        }
        catch (Exception e){
            System.out.println("Se ha producido un error interno");
        }*/

        // [CLAUDE] CAMBIADO: antes era "new Modelo().listarVideojuegos();"
        // Guardamos el modelo en una variable para poder usarlo varias veces y cerrarlo al final.
        Modelo modelo = new Modelo();                      // se queda: main seguirá creando el modelo

        // PRUEBA INSERTAR (temporal): juego nuevo con precio 99.99, como pide el enunciado
        Videojuego nuevo = new Videojuego("Super Mario Galaxy 3", "Nintendo Switch 2", 99.99); // sin id: lo pone MySQL
        System.out.println("Antes de insertar:   " + nuevo);   // idVideojuego=0
        modelo.insertarVideojuego(nuevo);
        System.out.println("Después de insertar: " + nuevo);   // ya tiene el id que asignó MySQL        System.out.println(modelo.listarVideojuegos().toString());

        // PRUEBA BUSCAR (temporal)
        System.out.println("Buscar id existente: " + modelo.buscarVideojuegoPorID(nuevo.getIdVideojuego()));
        System.out.println("Buscar id 9999:      " + modelo.buscarVideojuegoPorID(9999));   // debe salir null
        // [CLAUDE] AÑADIDO: cierra Hibernate al terminar. Luego se moverá al controlador.
        modelo.cerrar();
    }
}
