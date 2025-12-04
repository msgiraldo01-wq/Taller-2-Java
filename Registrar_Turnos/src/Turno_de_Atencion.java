import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class Turno_de_Atencion {

    /*
     * EJERCICIO: Registrar turnos de atención
     * * ESTRUCTURA ELEGIDA: Queue<String> implementada con LinkedList.
     * * JUSTIFICACIÓN:
     * - La necesidad es que los usuarios deben ser atendidos en el mismo orden
     * en que llegan, es decir, Primero en Entrar, Primero en Salir (FIFO - First In, First Out).
     * - La interfaz Queue del paquete java.util está diseñada específicamente para
     * representar colas FIFO.
     * - LinkedList es una de las clases que implementa la interfaz Queue, ofreciendo
     * operaciones eficientes de encolar (offer) y desencolar (poll) por los extremos.
     * - Por lo tanto, Queue es la estructura más adecuada para modelar la fila de turnos.
     */

    public static void main(String[] args) {
            try (Scanner sc = new Scanner(System.in)) {
            Queue<String> colaTurnos = new LinkedList<>();
            int opcion;

            do {
                mostrarMenu();

                if (sc.hasNextInt()) {
                    opcion = sc.nextInt();
                    sc.nextLine();
                } else {
                    System.out.println("⚠️ Entrada no válida. Por favor, ingresa un número de opción.");
                    sc.next();
                    opcion = 0;
                    continue;
                }

                System.out.println("---");

                switch (opcion) {
                    case 1:
                        registrarTurno(sc, colaTurnos);
                        break;
                    case 2:
                        atenderTurno(colaTurnos);
                        break;
                    case 3:
                        verTurnos(colaTurnos);
                        break;
                    case 4:
                        System.out.println("👋 Saliendo del sistema de gestión de turnos. ¡Hasta pronto!");
                        break;
                    default:
                        System.out.println("❌ Opción no válida. Por favor, selecciona un número del 1 al 4.");
                }

                if (opcion != 4) {
                    System.out.println("---");
                }

            } while (opcion != 4);

        }
    }

    /**
     * Muestra el menú de opciones.
     */
    private static void mostrarMenu() {
        System.out.println("\n🏥 CENTRO MÉDICO EL EDÉN - REGISTRO DE TURNOS 🏥");
        System.out.println("1. Registrar un nuevo turno");
        System.out.println("2. Atender siguiente turno");
        System.out.println("3. Ver turnos en espera");
        System.out.println("4. Salir");
        System.out.print("👉 Elige una opción: ");
    }

    /**
     * Registra un nuevo turno en la cola.
     * @param sc Scanner para leer la entrada del usuario.
     * @param colaTurnos La cola de turnos.
     */
    private static void registrarTurno(Scanner sc, Queue<String> colaTurnos) {
        System.out.print("👤 Ingresa el nombre del usuario: ");
        String nombre = sc.nextLine().trim();

        if (!nombre.isEmpty()) {
            colaTurnos.offer(nombre);
            System.out.println("✅ Turno registrado exitosamente para: " + nombre);
        } else {
            System.out.println("❗ Error: El nombre del usuario no puede estar vacío.");
        }
    }

    /**
     * Atiende al primer turno en la cola (FIFO).
     * @param colaTurnos La cola de turnos.
     */
    private static void atenderTurno(Queue<String> colaTurnos) {
        if (colaTurnos.isEmpty()) {
            System.out.println("✨ No hay turnos pendientes para atender.");
        } else {
            String atendido = colaTurnos.poll();
            System.out.println("➡️ Atendiendo al Usuario: **" + atendido + "**");
        }
    }

    /**
     * Muestra todos los turnos actualmente en espera.
     * @param colaTurnos La cola de turnos.
     */
    private static void verTurnos(Queue<String> colaTurnos) {
        if (colaTurnos.isEmpty()) {
            System.out.println("✨ No hay turnos en espera.");
        } else {
            System.out.println("📄 Turnos en espera (orden de atención - FIFO):");
            int i = 1;
            for (String t : colaTurnos) {
                System.out.println(" [" + i++ + "] " + t);
            }
        }
    }
}
