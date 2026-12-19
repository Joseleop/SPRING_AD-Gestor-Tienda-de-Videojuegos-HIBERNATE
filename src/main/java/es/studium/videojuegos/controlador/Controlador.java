package es.studium.videojuegos.controlador;

import es.studium.videojuegos.modelo.Modelo;
import es.studium.videojuegos.vista.Vista;

public class Controlador {
    private final Modelo modelo;
    private final Vista vista;

    public Controlador(Vista vista, Modelo modelo) {
        this.modelo = modelo;
        this.vista = vista;


        vista.setVisible(true);
    }
}
