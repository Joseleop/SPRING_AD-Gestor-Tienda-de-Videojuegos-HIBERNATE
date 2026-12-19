package es.studium.videojuegos;

import es.studium.videojuegos.modelo.Modelo;
import es.studium.videojuegos.modelo.Videojuego;

/**
 * MAIN DE PRUEBA (TEMPORAL): comprueba que el CRUD y las validaciones funcionan.
 * Los datos están escritos aquí solo para probar; la versión final los pedirá al usuario.
 */
public class PruebasModelo {

    // Una "prueba" es un bloque de código que puede lanzar cualquier excepción
    interface Prueba {
        void ejecutar() throws Exception;
    }

    // Ejecuta una prueba y muestra si ha ido bien o qué excepción ha saltado, sin parar el programa
    static void probar(String descripcion, Prueba prueba) {
        System.out.println("\n▶ " + descripcion);
        try {
            prueba.ejecutar();
        } catch (Exception e) {
            System.out.println("   ✋ " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }
    }

    static void main() {
        Modelo modelo = null;
        try {
            modelo = new Modelo();
            final Modelo m = modelo;   // copia final para poder usarla dentro de las pruebas

            System.out.println("\n================ CASOS CORRECTOS ================");

            probar("Listar todos", () -> m.listarVideojuegos().forEach(v -> System.out.println("   " + v)));

            Videojuego nuevo = new Videojuego("Hollow Knight: Silksong", "PC", 99.99);
            probar("Insertar juego válido (99.99 €)", () -> {
                m.insertarVideojuego(nuevo);
                System.out.println("   ✅ Insertado: " + nuevo);
            });

            probar("Buscar el insertado", () -> System.out.println("   ✅ " + m.buscarVideojuegoPorID(nuevo.getIdVideojuego())));

            probar("Actualizar el insertado (precio 89.99)", () -> {
                nuevo.setPrecio(89.99);
                System.out.println("   ✅ Actualizado: " + m.actualizarVideojuego(nuevo));
            });

            probar("Buscar id 9999 (no existe → null)", () -> System.out.println("   ⚠️ " + m.buscarVideojuegoPorID(9999)));
            probar("Actualizar id 9999 (no existe → false)", () ->
                    System.out.println("   ⚠️ " + m.actualizarVideojuego(new Videojuego(9999, "No existo", "PC", 10))));
            probar("Eliminar id 9999 (no existe → false)", () -> System.out.println("   ⚠️ " + m.eliminarVideojuego(9999)));

            System.out.println("\n================ ERRORES DE VALIDACIÓN (todos deben dar ✋) ================");

            probar("Insertar null",                  () -> m.insertarVideojuego(null));
            probar("Título vacío",                   () -> m.insertarVideojuego(new Videojuego("", "PC", 10)));
            probar("Título solo espacios",           () -> m.insertarVideojuego(new Videojuego("   ", "PC", 10)));
            probar("Título null",                    () -> m.insertarVideojuego(new Videojuego(null, "PC", 10)));
            probar("Título de 101 caracteres",       () -> m.insertarVideojuego(new Videojuego("x".repeat(101), "PC", 10)));
            probar("Plataforma vacía",               () -> m.insertarVideojuego(new Videojuego("Tetris", "", 10)));
            probar("Plataforma de 51 caracteres",    () -> m.insertarVideojuego(new Videojuego("Tetris", "x".repeat(51), 10)));
            probar("Precio negativo (-5)",           () -> m.insertarVideojuego(new Videojuego("Tetris", "PC", -5)));
            probar("Precio NaN",                     () -> m.insertarVideojuego(new Videojuego("Tetris", "PC", Double.NaN)));
            probar("Precio infinito",                () -> m.insertarVideojuego(new Videojuego("Tetris", "PC", Double.POSITIVE_INFINITY)));
            probar("Precio por encima del máximo",   () -> m.insertarVideojuego(new Videojuego("Tetris", "PC", 10000)));
            probar("Buscar id 0",                    () -> m.buscarVideojuegoPorID(0));
            probar("Eliminar id -1",                 () -> m.eliminarVideojuego(-1));
            probar("Actualizar null",                () -> m.actualizarVideojuego(null));
            probar("Actualizar con id 0",            () -> m.actualizarVideojuego(new Videojuego(0, "Tetris", "PC", 10)));

            System.out.println("\n================ LIMPIEZA ================");

            probar("Eliminar el insertado (→ true)", () -> System.out.println("   ✅ " + m.eliminarVideojuego(nuevo.getIdVideojuego())));
            probar("Listar al final (no debe aparecer Silksong ni ningún Tetris)",
                    () -> m.listarVideojuegos().forEach(v -> System.out.println("   " + v)));

        } catch (Exception e) {
            // Red de seguridad: por ejemplo, si Hibernate no puede arrancar al crear el Modelo
            System.out.println("ERROR GENERAL: " + e.getMessage());
            e.printStackTrace();
        } finally {
            if (modelo != null) {
                modelo.cerrar();
            }
        }
    }
}