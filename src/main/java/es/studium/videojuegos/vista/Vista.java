package es.studium.videojuegos.vista;

import javax.swing.*;

/**
 * Ventana principal de la aplicación.
 * Solo se encarga de mostrar información y recoger datos; no accede a la base de datos.
 */
public class Vista extends JFrame {

    private static final int ANCHO_VENTANA = 500;
    private static final int ALTO_VENTANA = 300;

    public Vista() {
        setTitle("Tienda de videojuegos");
        setSize(ANCHO_VENTANA, ALTO_VENTANA);   // [CLAUDE] CAMBIADO: usa las constantes en lugar de 500, 200
        setLocationRelativeTo(null);            // centrada en la pantalla
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        // [CLAUDE] QUITADO: //setVisible(true);  -> la ventana la muestra el Controlador cuando todo está listo
    }

    /**
     * Muestra un mensaje de error en un diálogo.
     * [CLAUDE] AÑADIDO: el contenido del método (antes estaba vacío).
     *
     * @param mensaje texto que verá el usuario
     */
    public void mostrarError(String mensaje) {
        // this = esta ventana: el diálogo aparece centrado sobre ella
        JOptionPane.showMessageDialog(this, mensaje, "Error", JOptionPane.ERROR_MESSAGE);
    }
}
