package es.studium.videojuegos;

import com.formdev.flatlaf.FlatDarkLaf;
import es.studium.videojuegos.controlador.Controlador;
import es.studium.videojuegos.modelo.Modelo;
import es.studium.videojuegos.vista.Vista;

import javax.swing.*;

// [CLAUDE] QUITADOS los imports que no se usaban (otros temas de FlatLaf, DAOException y Videojuego)
public class Main {
    static void main() {
        // El tema se tiene que cargar antes de crear cualquier componente
        FlatDarkLaf.setup();
        // [CLAUDE] QUITADO: comentario de setDefaultUncaughtExceptionHandler (decidimos no usarlo por ahora)

        SwingUtilities.invokeLater(() -> {
            Vista vista = null;
            Modelo modelo = null;
            try {
                vista = new Vista();
                modelo = new Modelo();
                new Controlador(vista, modelo);

            } catch (Exception e) {
                if (vista != null) {
                    vista.mostrarError(e.getMessage());
                } else {
                    System.err.println("No se pudo crear la ventana: " + e.getMessage());
                }
                e.printStackTrace();
                if (modelo != null) {
                    modelo.cerrar();
                }
                // [CLAUDE] QUITADO: System.out.println("Se ha producido un error interno"); (repetía el diálogo)
                System.exit(1);
            }
        });
    }
}
