package es.studium.videojuegos;

import es.studium.videojuegos.excepciones.DAOException;
import es.studium.videojuegos.modelo.Modelo;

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

        // [CLAUDE] AÑADIDO (TEMPORAL): imprime la lista. Luego lo hará la vista a través del controlador.
        System.out.println(modelo.listarVideojuegos().toString());

        // [CLAUDE] AÑADIDO: cierra Hibernate al terminar. Luego se moverá al controlador.
        modelo.cerrar();
    }
}
