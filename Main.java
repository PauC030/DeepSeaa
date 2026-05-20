import java.util.Scanner;

public class Main {

    public static void main(String[] args) { // Método principal para ejecutar el programa

        Scanner sc = new Scanner(System.in);

        Puerto puerto = new Puerto(); 

        int opcion; // Variable para almacenar la opción seleccionada por el usuario

        do {

            System.out.println("==============================");
            System.out.println("   SISTEMA PORTUARIO DEEPSEA");
            System.out.println("==============================");

            System.out.println("1. Registrar llegada de camion");
            System.out.println("2. Visualizar estado del barco");
            System.out.println("3. Descargar contenedor");
            System.out.println("4. Ver historial de movimientos");
            System.out.println("5. Mostrar reporte");
            System.out.println("6. Salir");

            System.out.print("Seleccione una opcion: ");

            opcion = sc.nextInt();// Leer la opción seleccionada por el usuario
            sc.nextLine();// Consumir el salto de línea después de leer el número

            switch (opcion) {// Estructura de control para ejecutar la acción correspondiente según la opción seleccionada por el usuario

                case 1:// Si el usuario selecciona la opción 1, se llama al método registrarCamion del objeto puerto, pasando el objeto Scanner como argumento para permitir la entrada de datos del camión

                    puerto.registrarCamion(sc);// Llamar al método registrarCamion del objeto puerto, pasando el objeto Scanner como argumento para permitir la entrada de datos del camión

                    break;

                case 2:// Si el usuario selecciona la opción 2, se llama al método mostrarBarco del objeto puerto para visualizar el estado actual del barco

                    puerto.mostrarBarco();// Llamar al método mostrarBarco del objeto puerto para visualizar el estado actual del barco

                    break;

                case 3:// Si el usuario selecciona la opción 3, se llama al método descargarContenedor del objeto puerto, pasando el objeto Scanner como argumento para permitir la entrada de datos del contenedor a descargar

                    puerto.descargarContenedor(sc);// Llamar al método descargarContenedor del objeto puerto, pasando el objeto Scanner como argumento para permitir la entrada de datos del contenedor a descargar

                    break;

                case 4:// Si el usuario selecciona la opción 4, se llama al método mostrarHistorial del objeto puerto para visualizar el historial de movimientos realizados en el puerto

                    puerto.mostrarHistorial();// Si el usuario selecciona la opción 4, se llama al método mostrarHistorial del objeto puerto para visualizar el historial de movimientos realizados en el puerto

                    break;

                case 5:// Si el usuario selecciona la opción 5, se llama al método mostrarReporte del objeto puerto para visualizar un reporte detallado de las operaciones realizadas en el puerto

                    puerto.mostrarReporte();// Si el usuario selecciona la opción 5, se llama al método mostrarReporte del objeto puerto para visualizar un reporte detallado de las operaciones realizadas en el puerto

                    break;

                case 6:// Si el usuario selecciona la opción 6, se muestra un mensaje indicando que el sistema se está cerrando y luego se sale del programa

                    System.out.println(
                            "Cerrando sistema DeepSea...");

                    break;

                default:// Si el usuario selecciona una opción no válida, se muestra un mensaje indicando que la opción es inválida

                    System.out.println(
                            "Opcion invalida.");
            }

        } while (opcion != 6); // El bucle se repetirá hasta que el usuario seleccione la opción 6 para salir del programa

        sc.close();
    }
}

