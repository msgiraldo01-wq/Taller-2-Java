import java.util.HashMap;
import java.util.InputMismatchException;
import java.util.Map;
import java.util.Scanner;

public class Consultar_Edades {

    /*
     * EJERCICIO: Consultar edades por nombre
     *
     * * ESTRUCTURA ELEGIDA: Map<String, Integer> implementado con HashMap.
     *
     * * JUSTIFICACIÓN:
     * - El problema requiere asociar de forma única un nombre (clave) con su edad (valor).
     * - La interfaz Map está diseñada específicamente para almacenar pares (clave, valor).
     * - HashMap es la implementación más común de Map, y ofrece búsquedas, inserciones
     * y eliminaciones extremadamente rápidas por clave (tiempo promedio O(1)),
     * lo cual cumple con el requerimiento de "consultar rápidamente" la edad.
     */

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            Map<String, Integer> edades = new HashMap<>();
            int opcion;

            do {
                mostrarMenu();

                if (sc.hasNextInt()) {
                    opcion = sc.nextInt();
                    sc.nextLine();
                } else {
                    System.out.println("⚠️ Entrada no válida. Por favor, ingresa una opción valida.");
                    sc.nextLine();
                    opcion = 0;
                    continue;
                }

                System.out.println("---");

                switch (opcion) {
                    case 1:
                        registrarPersona(sc, edades);
                        break;
                    case 2:
                        consultarEdad(sc, edades);
                        break;
                    case 3:
                        eliminarPersona(sc, edades);
                        break;
                    case 4:
                        verTodosLosRegistros(edades);
                        break;
                    case 5:
                        System.out.println("👋 Saliendo del sistema de consulta de edades.");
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

    // MÉTODOS DE GESTIÓN DEL MAP

    private static void mostrarMenu() {
        System.out.println("\n📖 GESTIÓN Y CONSULTA DE EDADES POR NOMBRE 📖");
        System.out.println("1. ➕ Registrar nueva persona y edad");
        System.out.println("2. 🔍 Consultar edad por nombre (Búsqueda rápida)");
        System.out.println("3. 🗑️ Eliminar persona");
        System.out.println("4. 📋 Ver todos los registros");
        System.out.println("5. 🚪 Salir");
        System.out.print("👉 Elige una opción: ");
    }

    private static void registrarPersona(Scanner sc, Map<String, Integer> edades) {
        System.out.print("👤 Ingresa el nombre de la persona: ");
        String nombre = sc.nextLine().trim();

        if (nombre.isEmpty()) {
            System.out.println("❗ Error: El nombre no puede estar vacío.");
            return;
        }

        System.out.print("🔢 Ingresa la edad de " + nombre + ": ");
        try {

            int edad = sc.nextInt();
            sc.nextLine();

            if (edad <= 0 || edad > 150) {
                System.out.println("🚫 Error: La edad debe ser un número positivo y razonable.");
                return;
            }

            Integer edadAnterior = edades.put(nombre, edad);

            if (edadAnterior != null) {
                System.out.println("✏️ Registro actualizado. La edad anterior de **" + nombre + "** era **" + edadAnterior + "** años, ahora es **" + edad + "**.");
            } else {
                System.out.println("✅ Registro guardado: **" + nombre + "** (" + edad + " años).");
            }

        } catch (InputMismatchException e) {
            System.out.println("🚫 Error: Por favor, ingresa la edad como un número entero válido.");
            sc.nextLine();
        }
    }

    private static void consultarEdad(Scanner sc, Map<String, Integer> edades) {
        if (edades.isEmpty()) {
            System.out.println("✨ No hay registros de edad para consultar.");
            return;
        }

        System.out.print("🔍 Ingresa el nombre a consultar: ");
        String consulta = sc.nextLine().trim();

        if (edades.containsKey(consulta)) {
            int edad = edades.get(consulta);
            System.out.println("✅ La edad de **" + consulta + "** es: **" + edad + "** años.");
        } else {
            System.out.println("❗ No se encontró registro para el nombre: **" + consulta + "**.");
        }
    }

    private static void eliminarPersona(Scanner sc, Map<String, Integer> edades) {
        if (edades.isEmpty()) {
            System.out.println("✨ No hay personas registradas para eliminar.");
            return;
        }

        System.out.print("🗑️ Ingresa el nombre de la persona a eliminar: ");
        String nombre = sc.nextLine().trim();

        Integer edadEliminada = edades.remove(nombre);

        if (edadEliminada != null) {
            System.out.println("✅ Persona **" + nombre + "** (" + edadEliminada + " años) eliminada correctamente.");
        } else {
            System.out.println("❗ Error: La persona **" + nombre + "** no se encuentra en el registro.");
        }
    }

    private static void verTodosLosRegistros(Map<String, Integer> edades) {
        if (edades.isEmpty()) {
            System.out.println("✨ El registro está vacío.");
        } else {
            System.out.println("📋 Lista completa de registros:");
            int i = 1;
            for (Map.Entry<String, Integer> entry : edades.entrySet()) {
                System.out.println(" [" + i++ + "] " + entry.getKey() + ": **" + entry.getValue() + "** años.");
            }
        }
    }
}