import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Guardar_Nombres_sin_Duplicados {

    /*
     * EJERCICIO: Guardar nombres sin duplicados
     *
     * * ESTRUCTURA ELEGIDA: Set<String> implementado con HashSet.
     *
     * * JUSTIFICACIÓN:
     * - La necesidad requiere gestionar una colección de estudiantes donde no se deben permitir nombres repetidos.
     * - La interfaz Set de Java garantiza por definición que no existan elementos duplicados,
     * lo cual se ajusta directamente al requerimiento.
     * - HashSet es la implementación de Set más eficiente para esta tarea, ya que
     * permite la inserción (add) y la comprobación de existencia (contains) en tiempo
     * promedio O(1), asegurando una alta velocidad para grandes volúmenes de datos.
     * - Por lo tanto, el uso de Set asegura la unicidad de los nombres de manera automática y eficiente.
     */

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            Set<String> nombres = new HashSet<>();
            int opcion;

            do {
                mostrarMenu();

                if (sc.hasNextInt()) {
                    opcion = sc.nextInt();
                    sc.nextLine();
                } else {
                    System.out.println("⚠️ Entrada no válida. Por favor, ingresa un número de opción.");
                    sc.nextLine();
                    opcion = 0;
                    continue;
                }

                System.out.println("---");

                switch (opcion) {
                    case 1:
                        agregarNombre(sc, nombres);
                        break;
                    case 2:
                        editarNombre(sc, nombres);
                        break;
                    case 3:
                        eliminarNombre(sc, nombres);
                        break;
                    case 4:
                        verNombres(nombres);
                        break;
                    case 5:
                        System.out.println("👋 Saliendo del sistema de registro de estudiantes. ¡Hasta pronto!");
                        break;
                    default:
                        System.out.println("❌ Opción no válida. Por favor, selecciona un número del 1 al 5.");
                }

                if (opcion != 5) {
                    System.out.println("---");
                }

            } while (opcion != 5);

        }
    }
    // MÉTODOS DE GESTIÓN DEL SET

    private static void mostrarMenu() {
        System.out.println("\n✅ REGISTRO DE ESTUDIANTES INSTITUTO SAGRADO CORAZON DE JESUS ✅");
        System.out.println("1. ➕ Ingresar nuevo estudiante");
        System.out.println("2. ✏️  Editar nombre de estudiante");
        System.out.println("3. 🗑️  Eliminar estudiante");
        System.out.println("4. 📋 Ver lista de estudiantes");
        System.out.println("5. 🚪 Salir");
        System.out.print("👉 Elige una opción: ");
    }

    private static void agregarNombre(Scanner sc, Set<String> nombres) {
        System.out.print("👤 Ingresa el nombre del nuevo estudiante: ");
        String nombre = sc.nextLine().trim();

        if (nombre.isEmpty()) {
            System.out.println("❗ Error: El nombre no puede estar vacío.");
            return;
        }

        if (nombres.add(nombre)) {
            System.out.println("✅ Estudiante registrado correctamente: " + nombre);
        } else {
            System.out.println("🚫 Error: El nombre **" + nombre + "** ya estaba registrado. No se permiten duplicados.");
        }
    }

    private static void eliminarNombre(Scanner sc, Set<String> nombres) {
        if (nombres.isEmpty()) {
            System.out.println("✨ No hay estudiantes registrados para eliminar.");
            return;
        }

        System.out.print("🗑️ Ingresa el nombre del estudiante a eliminar: ");
        String nombre = sc.nextLine().trim();

        if (nombres.remove(nombre)) {
            System.out.println("✅ Estudiante **" + nombre + "** eliminado correctamente.");
        } else {
            System.out.println("❗ Error: El estudiante **" + nombre + "** no se encuentra en la lista.");
        }
    }

    private static void editarNombre(Scanner sc, Set<String> nombres) {
        if (nombres.isEmpty()) {
            System.out.println("✨ No hay estudiantes registrados para editar.");
            return;
        }

        System.out.print("✏️ Ingresa el nombre **ACTUAL** del estudiante a editar: ");
        String nombreActual = sc.nextLine().trim();

        if (nombres.contains(nombreActual)) {
            System.out.print("✏️ Ingresa el nombre **NUEVO** para **" + nombreActual + "**: ");
            String nombreNuevo = sc.nextLine().trim();

            if (nombreNuevo.isEmpty()) {
                System.out.println("❗ Error: El nuevo nombre no puede estar vacío. Edición cancelada.");
                return;
            }

            if (nombres.contains(nombreNuevo)) {
                System.out.println("🚫 Error: El nombre **" + nombreNuevo + "** ya existe en la lista. Edición cancelada.");
                return;
            }

            nombres.remove(nombreActual);
            nombres.add(nombreNuevo);
            System.out.println("✅ Estudiante **" + nombreActual + "** editado a **" + nombreNuevo + "** correctamente.");

        } else {
            System.out.println("❗ Error: El estudiante **" + nombreActual + "** no se encuentra en la lista.");
        }
    }

    private static void verNombres(Set<String> nombres) {
        if (nombres.isEmpty()) {
            System.out.println("✨ No hay estudiantes registrados.");
        } else {
            System.out.println("📋 Estudiantes registrados (Total: " + nombres.size() + "):");
            int i = 1;

            for (String n : nombres) {
                System.out.println(" [" + i++ + "] " + n);
            }
        }
    }
}