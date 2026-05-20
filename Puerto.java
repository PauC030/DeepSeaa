import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
import java.util.Stack;
import java.util.Vector;

public class Puerto {

    private Barco barco; // Variable para almacenar el barco que se encuentra en el puerto

    private Queue<VehiculoCarga> colaCamiones;// Cola para almacenar los camiones que llegan al puerto

    private Stack<Movimiento> historial;// Pila para almacenar el historial de movimientos realizados en el puerto

    private Vector<String> entregas;// Vector para almacenar los registros de entregas realizadas en el puerto

    private double ingresos;// Variable para almacenar los ingresos totales generados por las operaciones del puerto

    public Puerto() {// Constructor para inicializar las variables del puerto

        barco = new Barco();// Inicializar el barco que se encuentra en el puerto

        colaCamiones = new LinkedList<>();// Inicializar la cola para almacenar los camiones que llegan al puerto

        historial = new Stack<>();// Inicializar la pila para almacenar el historial de movimientos realizados en el puerto

        entregas = new Vector<>();// Inicializar el vector para almacenar los registros de entregas realizadas en el puerto

        ingresos = 0;// Inicializar los ingresos totales generados por las operaciones del puerto

        cargarDatosIniciales();// Llamar al método para cargar datos iniciales en el barco, como la carga de contenedores en las zonas del barco
    }

    private void cargarDatosIniciales() {// Método para cargar datos iniciales en el barco, como la carga de contenedores en las zonas del barco

        barco.getMatriz()[0][0]// Agregar una carga normal con código "N001" y peso 1200 a la zona del barco ubicada en la fila 0 y columna 0
                .agregarCarga(new Normal("N001", 1200));// Agregar una carga normal con código "N001" y peso 1200 a la zona del barco ubicada en la fila 0 y columna 0

        barco.getMatriz()[0][0] // Agregar una carga refrigerada con código "R001" y peso 900 a la zona del barco ubicada en la fila 0 y columna 0
                .agregarCarga(new Refrigerada("R001", 900));// Agregar una carga refrigerada con código "R001" y peso 900 a la zona del barco ubicada en la fila 0 y columna 0

        barco.getMatriz()[1][2]
                .agregarCarga(new Inflamable("I001", 1500));

        barco.getMatriz()[1][2]
                .agregarCarga(new Normal("N002", 700));

        barco.getMatriz()[3][4]
                .agregarCarga(new Refrigerada("R002", 1100));

        barco.getMatriz()[4][1]
                .agregarCarga(new Inflamable("I002", 2000));
    }

    public void registrarCamion(Scanner sc) {

        System.out.print("Ingrese la placa del camion: ");

        String placa = sc.nextLine();// Leer la placa del camión ingresada por el usuario

        VehiculoCarga camion = new VehiculoCarga(placa); // Crear un nuevo objeto VehiculoCarga con la placa ingresada por el usuario

        colaCamiones.offer(camion);// Agregar el camión a la cola de camiones que esperan para descargar en el puerto

        historial.push( // Agregar un nuevo movimiento al historial de movimientos del puerto, indicando que llegó un camión con la placa ingresada por el usuario
                new Movimiento("Llego camion: " + placa));// Agregar un nuevo movimiento al historial de movimientos del puerto, indicando que llegó un camión con la placa ingresada por el usuario

        System.out.println(// Mostrar un mensaje indicando que el camión fue registrado correctamente en el puerto
                "Camion registrado correctamente.");
    }

    public void mostrarBarco() { // Método para mostrar el estado actual del barco, mostrando la cantidad de contenedores en cada zona del barco

        ZonaBarco[][] matriz = barco.getMatriz();// Obtener la matriz de zonas del barco para mostrar su estado actual

        System.out.println("===== ESTADO DEL BARCO =====");// Mostrar un encabezado para indicar que se está mostrando el estado del barco

        for (int i = 0; i < matriz.length; i++) { // Recorrer las filas de la matriz de zonas del barco

            for (int j = 0; j < matriz[i].length; j++) {// Recorrer las columnas de la matriz de zonas del barco

                System.out.printf(
                        "[%2d] ",// Mostrar la cantidad de contenedores en la zona del barco ubicada en la fila i y columna j, utilizando un formato para alinear los números
                        matriz[i][j].cantidadContenedores());// Mostrar la cantidad de contenedores en la zona del barco ubicada en la fila i y columna j, utilizando un formato para alinear los números
            }

            System.out.println();
        }
    }

    public void descargarContenedor(Scanner sc) {

        if (colaCamiones.isEmpty()) { // Verificar si la cola de camiones que esperan para descargar en el puerto está vacía, lo que indicaría que no hay camiones disponibles para realizar la descarga

            System.out.println(
                    "No hay camiones esperando.");

            return;
        }

        System.out.print("Fila de la zona (0-4): ");

        int fila = sc.nextInt(); // Leer la fila de la zona del barco ingresada por el usuario para descargar el contenedor

        System.out.print("Columna de la zona (0-4): ");

        int columna = sc.nextInt(); // Leer la columna de la zona del barco ingresada por el usuario para descargar el contenedor

        sc.nextLine();// Consumir el salto de línea después de leer los números para evitar problemas al leer la siguiente entrada de texto

        if (fila < 0 || fila > 4
                || columna < 0 || columna > 4) { // Verificar si la fila o columna ingresada por el usuario está fuera del rango válido (0-4), lo que indicaría que la posición de la zona del barco es inválida para realizar la descarga

            System.out.println("Posicion invalida.");

            return;// Salir del método si la posición de la zona del barco es inválida para realizar la descarga
        }

        ZonaBarco zona =
                barco.getMatriz()[fila][columna];// Obtener la zona del barco ubicada en la fila y columna ingresada por el usuario para realizar la descarga del contenedor

        if (zona.getPila().isEmpty()) { // Verificar si la pila de cargas en la zona del barco está vacía, lo que indicaría que no hay contenedores disponibles para descargar en esa zona del barco

            System.out.println(
                    "No hay contenedores en esta zona.");

            return;
        }

        /*
         * Retirar temporalmente
         * para verificar estabilidad REAL
         */

        Carga carga = zona.retirarCarga(); // Retirar temporalmente la carga superior de la pila de cargas en la zona del barco para verificar la estabilidad del barco después de retirar esa carga

        if (!validarEstabilidad()) {// Verificar si el barco sigue siendo estable después de retirar la carga temporalmente, lo que indicaría que la descarga de esa carga no es segura para realizar debido al riesgo de volcamiento del barco

            zona.agregarCarga(carga);// Volver a agregar la carga a la pila de cargas en la zona del barco si se determina que la descarga de esa carga no es segura para realizar debido al riesgo de volcamiento del barco

            System.out.println(
                    "Operacion detenida por riesgo de volcamiento.");

            return;
        }

        VehiculoCarga camion = colaCamiones.poll();// Retirar el camión que está al frente de la cola de camiones que esperan para descargar en el puerto, lo que indicaría que ese camión es el que realizará la descarga del contenedor retirado de la zona del barco

        String registro =// Crear un registro de la descarga realizada, indicando el código del contenedor descargado y la placa del camión que realizó la descarga
                "Contenedor " 
                + carga.getCodigo()// Crear un registro de la descarga realizada, indicando el código del contenedor descargado y la placa del camión que realizó la descarga
                + " descargado en camion "// Crear un registro de la descarga realizada, indicando el código del contenedor descargado y la placa del camión que realizó la descarga
                + camion.getPlaca();// Crear un registro de la descarga realizada, indicando el código del contenedor descargado y la placa del camión que realizó la descarga

        historial.push(new Movimiento(registro));// Agregar un nuevo movimiento al historial de movimientos del puerto, indicando el registro de la descarga realizada

        entregas.add(registro);// Agregar el registro de la descarga realizada al vector de entregas realizadas en el puerto

        double costo = carga.calcularCosto();// Calcular el costo de la carga descargada utilizando el método calcularCosto de la clase Carga, lo que indicaría el costo asociado a la descarga de esa carga

        ingresos += costo;// Sumar el costo de la carga descargada a los ingresos totales generados por las operaciones del puerto, lo que indicaría el aumento en los ingresos debido a la descarga de esa carga

        int altura = zona.cantidadContenedores() + 1;// Calcular la altura de la carga descargada en la zona del barco, lo que indicaría la posición vertical de esa carga en la pila de cargas de esa zona del barco antes de ser retirada para la descarga

        double tiempoGrua =
                calcularTiempoGrua(
                        carga.getPeso(),
                        altura);

        double eficiencia =
                calcularEEO(
                        carga.getPeso(),
                        altura,
                        tiempoGrua,
                        50);

        double consumo =
                calcularConsumo(
                        20,
                        carga.getPeso(),
                        0.3,
                        15);

        System.out.println(
                "=== DESCARGA EXITOSA =====");

        System.out.println(
                "Camion: "
                + camion.getPlaca());

        System.out.println(
                "Carga: "
                + carga); // Mostrar la información de la carga descargada utilizando el método toString de la clase Carga, lo que indicaría el código y peso de esa carga

        System.out.println(
                "Costo transporte: "
                + costo);

        System.out.println(
                "Consumo combustible: "
                + consumo);

        System.out.println(
                "Tiempo estimado grua: "
                + tiempoGrua);

        System.out.println(
                "EEO: "
                + eficiencia);
    }

    public void mostrarHistorial() { // Método para mostrar el historial de movimientos realizados en el puerto, mostrando cada movimiento registrado en la pila de historial

        System.out.println(
                "===== HISTORIAL =====");

        if (historial.isEmpty()) {// Verificar si la pila de historial de movimientos del puerto está vacía, lo que indicaría que no hay movimientos registrados en el puerto para mostrar

            System.out.println(
                    "No hay movimientos registrados.");

            return;// Salir del método si no hay movimientos registrados en el puerto para mostrar
        }

        for (Movimiento m : historial) {// Recorrer cada movimiento registrado en la pila de historial de movimientos del puerto para mostrar su información, lo que indicaría el detalle de cada movimiento realizado en el puerto

            System.out.println(m);// Mostrar la información de cada movimiento registrado en la pila de historial de movimientos del puerto utilizando el método toString de la clase Movimiento, lo que indicaría el detalle de cada movimiento realizado en el puerto
        }
    }

    public void mostrarReporte() {// Método para mostrar un reporte del estado actual del barco, la estabilidad del barco, los ingresos totales generados por las operaciones del puerto y el total de entregas realizadas en el puerto

        double ladoIzquierdo = 0;// Variable para acumular el peso total de las cargas en el lado izquierdo del barco, sumando el peso de las cargas en las zonas del barco ubicadas en las columnas 0, 1 y 2

        double ladoDerecho = 0;// Variable para acumular el peso total de las cargas en el lado derecho del barco, sumando el peso de las cargas en las zonas del barco ubicadas en las columnas 3 y 4

        ZonaBarco[][] matriz = barco.getMatriz();// Obtener la matriz de zonas del barco para calcular el peso total de las cargas en el lado izquierdo y derecho del barco, sumando el peso de las cargas en cada zona del barco según su ubicación en la matriz

        for (int i = 0; i < 5; i++) {// Recorrer las filas de la matriz de zonas del barco para calcular el peso total de las cargas en el lado izquierdo y derecho del barco, sumando el peso de las cargas en cada zona del barco según su ubicación en la matriz

            for (int j = 0; j < 5; j++) {// Recorrer las columnas de la matriz de zonas del barco para calcular el peso total de las cargas en el lado izquierdo y derecho del barco, sumando el peso de las cargas en cada zona del barco según su ubicación en la matriz

                double peso =// Variable para almacenar el peso de las cargas en la zona del barco ubicada en la fila i y columna j, utilizando el método calcularPesoZona de la clase ZonaBarco para obtener el peso total de las cargas en esa zona del barco
                        matriz[i][j].calcularPesoZona();// Variable para almacenar el peso de las cargas en la zona del barco ubicada en la fila i y columna j, utilizando el método calcularPesoZona de la clase ZonaBarco para obtener el peso total de las cargas en esa zona del barco

                if (j <= 1) {// Si la columna j es menor o igual a 1, sumar el peso de las cargas en esa zona del barco al lado izquierdo del barco, lo que indicaría que esa zona del barco pertenece al lado izquierdo del barco

                    ladoIzquierdo += peso;//agregar el peso de las cargas en la zona del barco ubicada en la fila i y columna j al lado izquierdo del barco, lo que indicaría que esa zona del barco pertenece al lado izquierdo del barco
                }

                else if (j >= 3) {// Si la columna j es mayor o igual a 3, sumar el peso de las cargas en esa zona del barco al lado derecho del barco, lo que indicaría que esa zona del barco pertenece al lado derecho del barco

                    ladoDerecho += peso;//agregar el peso de las cargas en la zona del barco ubicada en la fila i y columna j al lado derecho del barco, lo que indicaría que esa zona del barco pertenece al lado derecho del barco
                }
            }
        }

        System.out.println(
                "===== REPORTE =====");

        System.out.println(
                "Peso lado izquierdo: "
                + ladoIzquierdo);// Mostrar el peso total de las cargas en el lado izquierdo del barco, lo que indicaría la cantidad de peso que hay en ese lado del barco debido a las cargas apiladas en las zonas del barco ubicadas en las columnas 0, 1 y 2

        System.out.println(
                "Peso lado derecho: "
                + ladoDerecho);// Mostrar el peso total de las cargas en el lado derecho del barco, lo que indicaría la cantidad de peso que hay en ese lado del barco debido a las cargas apiladas en las zonas del barco ubicadas en las columnas 3 y 4

        double momentoIzq =
                calcularMomento(ladoIzquierdo, 2);// Calcular el momento del lado izquierdo del barco utilizando el método calcularMomento, pasando el peso total de las cargas en el lado izquierdo y la distancia al centro del barco (2) como argumentos, lo que indicaría la fuerza de giro que ejerce el peso en el lado izquierdo del barco debido a su distancia al centro del barco

        double momentoDer =
                calcularMomento(ladoDerecho, 2);// Calcular el momento del lado derecho del barco utilizando el método calcularMomento, pasando el peso total de las cargas en el lado derecho y la distancia al centro del barco (2) como argumentos, lo que indicaría la fuerza de giro que ejerce el peso en el lado derecho del barco debido a su distancia al centro del barco

        System.out.println(
                "Momento izquierdo: "
                + momentoIzq);// Mostrar el momento del lado izquierdo del barco, lo que indicaría la fuerza de giro que ejerce el peso en el lado izquierdo del barco debido a su distancia al centro del barco

        System.out.println(
                "Momento derecho: "
                + momentoDer);// Mostrar el momento del lado derecho del barco, lo que indicaría la fuerza de giro que ejerce el peso en el lado derecho del barco debido a su distancia al centro del barco

        if (validarEstabilidad()) {// Verificar si el barco es estable utilizando el método validarEstabilidad, lo que indicaría si el barco está en una condición segura para operar o si existe un riesgo de volcamiento debido a la distribución del peso en el barco

            System.out.println(
                    "Estado del barco: ESTABLE");
        }

        else {

            System.out.println(
                    "Estado del barco: INESTABLE");
        }

        System.out.println(
                "Ingresos totales: "
                + ingresos);// Mostrar los ingresos totales generados por las operaciones del puerto, lo que indicaría la cantidad de dinero que ha ingresado al puerto debido a las descargas realizadas

        System.out.println(
                "Total entregas realizadas: "
                + entregas.size());// Mostrar el total de entregas realizadas en el puerto, lo que indicaría la cantidad de descargas que se han realizado en el puerto, utilizando el tamaño del vector de entregas para obtener esa información
    }

    private boolean validarEstabilidad() { // Método para validar la estabilidad del barco, calculando el peso total de las cargas en el lado izquierdo y derecho del barco, así como el momento de cada lado, y comparando los momentos para determinar si el barco está en una condición estable o inestable

        double izquierda = 0;// Variable para acumular el peso total de las cargas en el lado izquierdo del barco, sumando el peso de las cargas en las zonas del barco ubicadas en las columnas 0, 1 y 2

        double derecha = 0;// Variable para acumular el peso total de las cargas en el lado derecho del barco, sumando el peso de las cargas en las zonas del barco ubicadas en las columnas 3 y 4

        double momentoIzquierda = 0;// Variable para acumular el momento del lado izquierdo del barco, sumando el momento de cada zona del barco ubicada en las columnas 0, 1 y 2

        double momentoDerecha = 0;// Variable para acumular el momento del lado derecho del barco, sumando el momento de cada zona del barco ubicada en las columnas 3 y 4

        ZonaBarco[][] matriz = barco.getMatriz();// Obtener la matriz de zonas del barco para calcular el peso total de las cargas en el lado izquierdo y derecho del barco, así como el momento de cada lado, sumando el peso y momento de las cargas en cada zona del barco según su ubicación en la matriz

        for (int i = 0; i < 5; i++) {

            for (int j = 0; j < 5; j++) {

                double peso =
                        matriz[i][j].calcularPesoZona();// Variable para almacenar el peso de las cargas en la zona del barco ubicada en la fila i y columna j, utilizando el método calcularPesoZona de la clase ZonaBarco para obtener el peso total de las cargas en esa zona del barco

                if (j <= 1) {// Si la columna j es menor o igual a 1, sumar el peso de las cargas en esa zona del barco al lado izquierdo del barco, y calcular el momento de esa zona del barco para acumularlo al momento total del lado izquierdo del barco, lo que indicaría que esa zona del barco pertenece al lado izquierdo del barco

                    izquierda += peso;//agregar el peso de las cargas en la zona del barco ubicada en la fila i y columna j al lado izquierdo del barco, lo que indicaría que esa zona del barco pertenece al lado izquierdo del barco

                    momentoIzquierda +=
                            calcularMomento(// Calcular el momento de la zona del barco ubicada en la fila i y columna j utilizando el método calcularMomento, pasando el peso de las cargas en esa zona del barco y la distancia al centro del barco (j + 1) como argumentos, lo que indicaría la fuerza de giro que ejerce el peso en esa zona del barco debido a su distancia al centro del barco
                                    peso,
                                    j + 1);// Calcular el momento de la zona del barco ubicada en la fila i y columna j utilizando el método calcularMomento, pasando el peso de las cargas en esa zona del barco y la distancia al centro del barco (j + 1) como argumentos, lo que indicaría la fuerza de giro que ejerce el peso en esa zona del barco debido a su distancia al centro del barco
                }

                else if (j >= 3) {// Si la columna j es mayor o igual a 3, sumar el peso de las cargas en esa zona del barco al lado derecho del barco, y calcular el momento de esa zona del barco para acumularlo al momento total del lado derecho del barco, lo que indicaría que esa zona del barco pertenece al lado derecho del barco

                    derecha += peso; //agregar el peso de las cargas en la zona del barco ubicada en la fila i y columna j al lado derecho del barco, lo que indicaría que esa zona del barco pertenece al lado derecho del barco

                    momentoDerecha +=// Calcular el momento de la zona del barco ubicada en la fila i y columna j utilizando el método calcularMomento, pasando el peso de las cargas en esa zona del barco y la distancia al centro del barco (j - 2) como argumentos, lo que indicaría la fuerza de giro que ejerce el peso en esa zona del barco debido a su distancia al centro del barco
                            calcularMomento(
                                    peso,//Calcular el momento de la zona del barco ubicada en la fila i y columna j utilizando el método calcularMomento, pasando el peso de las cargas en esa zona del barco y la distancia al centro del barco (j - 2) como argumentos, lo que indicaría la fuerza de giro que ejerce el peso en esa zona del barco debido a su distancia al centro del barco
                                    j - 2);// Calcular el momento de la zona del barco ubicada en la fila i y columna j utilizando el método calcularMomento, pasando el peso de las cargas en esa zona del barco y la distancia al centro del barco (j - 2) como argumentos, lo que indicaría la fuerza de giro que ejerce el peso en esa zona del barco debido a su distancia al centro del barco
                }
            }
        }

        double mayor = // Variable para almacenar el mayor momento entre el lado izquierdo y derecho del barco, utilizando la función Math.max para comparar el momento del lado izquierdo y derecho del barco, lo que indicaría cuál de los dos lados del barco ejerce una mayor fuerza de giro debido a la distribución del peso en el barco
                Math.max(//Variable para almacenar el mayor momento entre el lado izquierdo y derecho del barco, utilizando la función Math.max para comparar el momento del lado izquierdo y derecho del barco, lo que indicaría cuál de los dos lados del barco ejerce una mayor fuerza de giro debido a la distribución del peso en el barco
                        momentoIzquierda,
                        momentoDerecha);

        double menor =
                Math.min( // Variable para almacenar el menor momento entre el lado izquierdo y derecho del barco, utilizando la función Math.min para comparar el momento del lado izquierdo y derecho del barco, lo que indicaría cuál de los dos lados del barco ejerce una menor fuerza de giro debido a la distribución del peso en el barco
                        momentoIzquierda,
                        momentoDerecha);

        if (menor == 0) {// Verificar si el menor momento es igual a 0, lo que indicaría que uno de los lados del barco no tiene peso o momento, lo que haría que la comparación de los momentos no sea válida para determinar la estabilidad del barco, y en ese caso se consideraría que el barco es estable debido a que no hay un desequilibrio significativo entre los lados del barco

            return true;// Retornar true si el menor momento es igual a 0, lo que indicaría que el barco es estable debido a que no hay un desequilibrio significativo entre los lados del barco
        }

        double diferencia = // Variable para calcular la diferencia porcentual entre el mayor y menor momento, utilizando la fórmula de diferencia porcentual ((mayor - menor) / menor) * 100, lo que indicaría el grado de desequilibrio entre los lados del barco debido a la distribución del peso en el barco
                ((mayor - menor)
                / menor) * 100; // Variable para calcular la diferencia porcentual entre el mayor y menor momento, utilizando la fórmula de diferencia porcentual ((mayor - menor) / menor) * 100, lo que indicaría el grado de desequilibrio entre los lados del barco debido a la distribución del peso en el barco

        return diferencia <= 30;// Retornar true si la diferencia porcentual entre el mayor y menor momento es menor o igual a 30%, lo que indicaría que el barco es estable debido a que el desequilibrio entre los lados del barco no supera ese umbral, y retornar false si la diferencia porcentual es mayor a 30%, lo que indicaría que el barco es inestable debido a que el desequilibrio entre los lados del barco supera ese umbral
    }

    /*
     * FORMULA DEL MOMENTO
     * M = m * d
     */
    public double calcularMomento( // Método para calcular el momento utilizando la fórmula M = m * d, donde m es la masa o peso de las cargas y d es la distancia al centro del barco, lo que indicaría la fuerza de giro que ejerce el peso en una zona del barco debido a su distancia al centro del barco
            double masa,// Variable para representar la masa o peso de las cargas en una zona del barco, lo que indicaría la cantidad de peso que hay en esa zona del barco debido a las cargas apiladas en esa zona del barco
            double distancia) {// Variable para representar la distancia al centro del barco, lo que indicaría la posición horizontal de esa zona del barco con respecto al centro del barco, y que afecta la fuerza de giro que ejerce el peso en esa zona del barco debido a su distancia al centro del barco

        return masa * distancia;// Retornar el resultado de multiplicar la masa o peso de las cargas por la distancia al centro del barco, lo que indicaría la fuerza de giro que ejerce el peso en esa zona del barco debido a su distancia al centro del barco
    }

    /*
     * Consumo:
     * Cbase + (PesoTotal * Coeficiente * Distancia)
     */
    public double calcularConsumo(// Método para calcular el consumo de combustible utilizando la fórmula C = Cbase + (PesoTotal * Coeficiente * Distancia), donde Cbase es el consumo base, PesoTotal es el peso total de las cargas, Coeficiente es un factor que representa la eficiencia del transporte y Distancia es la distancia recorrida, lo que indicaría el consumo de combustible asociado a una operación de transporte en el puerto
            double cBase,// Variable para representar el consumo base, lo que indicaría la cantidad de combustible que se consume en una operación de transporte sin considerar el peso de las cargas, la eficiencia del transporte o la distancia recorrida
            double pesoTotal,// Variable para representar el peso total de las cargas, lo que indicaría la cantidad de peso que hay en las cargas que se están transportando, y que afecta el consumo de combustible debido a la mayor cantidad de peso que se debe mover durante la operación de transporte
            double coeficienteFriccion,// Variable para representar el coeficiente de fricción o eficiencia del transporte, lo que indicaría la eficiencia del transporte en términos de consumo de combustible, y que afecta el consumo de combustible debido a la mayor o menor eficiencia del transporte durante la operación de transporte
            double distancia) {// Variable para representar la distancia recorrida durante la operación de transporte, lo que indicaría la cantidad de distancia que se debe recorrer durante la operación de transporte, y que afecta el consumo de combustible debido a la mayor o menor distancia que se debe recorrer durante la operación de transporte

        return cBase// Retornar el resultado de la fórmula de consumo de combustible, sumando el consumo base con el producto del peso total de las cargas, el coeficiente de fricción o eficiencia del transporte, y la distancia recorrida, lo que indicaría el consumo de combustible asociado a una operación de transporte en el puerto
                + (pesoTotal// Retornar el resultado de la fórmula de consumo de combustible, sumando el consumo base con el producto del peso total de las cargas, el coeficiente de fricción o eficiencia del transporte, y la distancia recorrida, lo que indicaría el consumo de combustible asociado a una operación de transporte en el puerto
                * coeficienteFriccion// Retornar el resultado de la fórmula de consumo de combustible, sumando el consumo base con el producto del peso total de las cargas, el coeficiente de fricción o eficiencia del transporte, y la distancia recorrida, lo que indicaría el consumo de combustible asociado a una operación de transporte en el puerto
                * distancia);// Retornar el resultado de la fórmula de consumo de combustible, sumando el consumo base con el producto del peso total de las cargas, el coeficiente de fricción o eficiencia del transporte, y la distancia recorrida, lo que indicaría el consumo de combustible asociado a una operación de transporte en el puerto
    }

    /*
     * Funcion cuadratica
     * para tiempo de grua
     */
    public double calcularTiempoGrua(// Método para calcular el tiempo estimado de la grúa para realizar una operación de descarga utilizando una función cuadrática, donde el tiempo estimado se calcula como 0.5 * altura^2 + (peso / 1000), lo que indicaría el tiempo estimado de la grúa para realizar la operación de descarga en función del peso de la carga y la altura a la que se encuentra esa carga en la pila de cargas de la zona del barco
            double peso,// Variable para representar el peso de la carga que se va a descargar, lo que indicaría la cantidad de peso que se debe mover durante la operación de descarga, y que afecta el tiempo estimado de la grúa para realizar esa operación de descarga
            int altura) {// Variable para representar la altura a la que se encuentra la carga que se va a descargar en la pila de cargas de la zona del barco, lo que indicaría la posición vertical de esa carga en la pila de cargas, y que afecta el tiempo estimado de la grúa para realizar la operación de descarga debido a la mayor o menor altura a la que se encuentra esa carga en la pila de cargas

        return (0.5 * altura * altura)// Retornar el resultado de la función cuadrática para calcular el tiempo estimado de la grúa, sumando el resultado de 0.5 * altura^2 con el resultado de peso / 1000, lo que indicaría el tiempo estimado de la grúa para realizar la operación de descarga en función del peso de la carga y la altura a la que se encuentra esa carga en la pila de cargas de la zona del barco
                + (peso / 1000.0);// Retornar el resultado de la función cuadrática para calcular el tiempo estimado de la grúa, sumando el resultado de 0.5 * altura^2 con el resultado de peso / 1000, lo que indicaría el tiempo estimado de la grúa para realizar la operación de descarga en función del peso de la carga y la altura a la que se encuentra esa carga en la pila de cargas de la zona del barco
    }

    /*
     * Formula EEO
     */
    public double calcularEEO(// Método para calcular la EEO (Eficiencia Energética Operacional) utilizando la fórmula EEO = (Peso * Altura) / (TiempoGrua * ConsumoElectrico), donde Peso es el peso de la carga, Altura es la altura a la que se encuentra la carga en la pila de cargas de la zona del barco, TiempoGrua es el tiempo estimado de la grúa para realizar la operación de descarga, y ConsumoElectrico es el consumo eléctrico asociado a esa operación de descarga, lo que indicaría la eficiencia energética operacional de esa operación de descarga en función del peso, altura, tiempo estimado de la grúa y consumo eléctrico asociados a esa operación de descarga
            double peso,// Variable para representar el peso de la carga que se va a descargar, lo que indicaría la cantidad de peso que se debe mover durante la operación de descarga, y que afecta la eficiencia energética operacional de esa operación de descarga debido a la mayor o menor cantidad de peso que se debe mover durante esa operación de descarga
            int altura,// Variable para representar la altura a la que se encuentra la carga que se va a descargar en la pila de cargas de la zona del barco, lo que indicaría la posición vertical de esa carga en la pila de cargas, y que afecta la eficiencia energética operacional de esa operación de descarga debido a la mayor o menor altura a la que se encuentra esa carga en la pila de cargas
            double tiempoGrua,// Variable para representar el tiempo estimado de la grúa para realizar la operación de descarga, lo que indicaría el tiempo que se estima que la grúa tardará en realizar esa operación de descarga, y que afecta la eficiencia energética operacional de esa operación de descarga debido a la mayor o menor cantidad de tiempo que se estima que la grúa tardará en realizar esa operación de descarga
            double consumoElectrico) {// Variable para representar el consumo eléctrico asociado a la operación de descarga, lo que indicaría la cantidad de energía eléctrica que se consume durante esa operación de descarga, y que afecta la eficiencia energética operacional de esa operación de descarga debido a la mayor o menor cantidad de energía eléctrica que se consume durante esa operación de descarga

        return (peso * altura)// Retornar el resultado de la fórmula para calcular la EEO, multiplicando el peso de la carga por la altura a la que se encuentra esa carga en la pila de cargas de la zona del barco, y dividiendo ese resultado por el producto del tiempo estimado de la grúa para realizar la operación de descarga y el consumo eléctrico asociado a esa operación de descarga, lo que indicaría la eficiencia energética operacional de esa operación de descarga en función del peso, altura, tiempo estimado de la grúa y consumo eléctrico asociados a esa operación de descarga
                / (tiempoGrua// Retornar el resultado de la fórmula para calcular la EEO, multiplicando el peso de la carga por la altura a la que se encuentra esa carga en la pila de cargas de la zona del barco, y dividiendo ese resultado por el producto del tiempo estimado de la grúa para realizar la operación de descarga y el consumo eléctrico asociado a esa operación de descarga, lo que indicaría la eficiencia energética operacional de esa operación de descarga en función del peso, altura, tiempo estimado de la grúa y consumo eléctrico asociados a esa operación de descarga
                * consumoElectrico);// Retornar el resultado de la fórmula para calcular la EEO, multiplicando el peso de la carga por la altura a la que se encuentra esa carga en la pila de cargas de la zona del barco, y dividiendo ese resultado por el producto del tiempo estimado de la grúa para realizar la operación de descarga y el consumo eléctrico asociado a esa operación de descarga, lo que indicaría la eficiencia energética operacional de esa operación de descarga en función del peso, altura, tiempo estimado de la grúa y consumo eléctrico asociados a esa operación de descarga
    }
}