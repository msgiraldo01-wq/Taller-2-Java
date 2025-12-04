import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;

public class Editor_de_textos {
    public static void main(String[] args) {
        /*
         * EJERCICIO: Insertar elementos en medio frecuentemente
         *
         * Estructura elegida: List<String> implementada con LinkedList.
         *
         * JUSTIFICACIÓN:
         * - El problema describe un sistema de edición de texto donde se insertan
         *   palabras frecuentemente en posiciones intermedias.
         * - En un arreglo (o ArrayList), insertar en el medio implica mover muchos
         *   elementos hacia la derecha, lo cual es costoso.
         * - LinkedList almacena los elementos en nodos enlazados, por lo que
         *   insertar en una posición dada puede ser más eficiente al no requerir
         *   mover todos los elementos contiguos como en un arreglo.
         * - Por eso, LinkedList es más adecuada para escenarios con muchas
         *   inserciones en el medio de la estructura.
         */

        Scanner sc = new Scanner(System.in);
        List<String> texto = new LinkedList<>();

        int opcion;

        do {
            System.out.println("\n=== EDITOR DE TEXTO SIMPLE ===");
            System.out.println("1. Agregar palabra al final");
            System.out.println("2. Insertar palabra en una posición");
            System.out.println("3. Mostrar texto completo");
            System.out.println("4. Salir");
            System.out.print("Elige una opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    System.out.print("Palabra a agregar al final: ");
                    String palabraFinal = sc.nextLine();
                    texto.add(palabraFinal); // agrega al final
                    System.out.println("Palabra agregada al final.");
                    break;

                case 2:
                    System.out.print("Palabra a insertar: ");
                    String palabra = sc.nextLine();

                    System.out.print("Posición donde insertar (0 a " + texto.size() + "): ");
                    int pos = sc.nextInt();
                    sc.nextLine(); // limpiar buffer

                    if (pos < 0 || pos > texto.size()) {
                        System.out.println("Posición inválida.");
                    } else {
                        /*
                         * En LinkedList, la inserción en una posición intermedia
                         * se realiza sin desplazar todos los elementos contiguos
                         * en memoria como en un arreglo. Java se encarga de
                         * ajustar los enlaces de los nodos.
                         */
                        texto.add(pos, palabra);
                        System.out.println("Palabra insertada en la posición " + pos + ".");
                    }
                    break;

                case 3:
                    if (texto.isEmpty()) {
                        System.out.println("El texto está vacío.");
                    } else {
                        System.out.println("Texto actual:");

                        for (String p : texto) {
                            System.out.print(p + " ");
                        }
                        System.out.println(); // salto de línea
                    }
                    break;

                case 4:
                    System.out.println("Saliendo del editor de texto...");
                    break;

                default:
                    System.out.println("Opción inválida, intenta de nuevo.");
            }

        } while (opcion != 4);

        sc.close();
    }
}
