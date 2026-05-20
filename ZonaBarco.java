import java.util.Stack;

public class ZonaBarco {

    private Stack<Carga> pila; // Pila de objetos Carga para representar las cargas apiladas en la zona del barco

    public ZonaBarco() {
        pila = new Stack<>(); // Constructor para inicializar la pila de cargas en la zona del barco
    }

    public void agregarCarga(Carga c) {// Método para agregar una carga a la zona del barco, verificando que la pila no esté llena (máximo 5 cargas) antes de agregarla

        if (pila.size() < 5) {
            pila.push(c);// Agregar la carga a la pila de cargas en la zona del barco si no se ha alcanzado el límite de 5 cargas
        } else {
            System.out.println("La pila ya esta llena");// Mostrar un mensaje indicando que la pila de cargas en la zona del barco ya está llena si se intenta agregar una carga cuando ya hay 5 cargas apiladas
        }
    }

    public Carga retirarCarga() {

        if (!pila.isEmpty()) {// Método para retirar una carga de la zona del barco, verificando que la pila no esté vacía antes de retirar la carga superior
            return pila.pop();// Retirar y retornar la carga superior de la pila de cargas en la zona del barco si no está vacía
        }

        return null; // Retornar null si se intenta retirar una carga cuando la pila de cargas en la zona del barco está vacía, indicando que no hay cargas para retirar
    }

    public double calcularPesoZona() {// Método para calcular el peso total de las cargas en la zona del barco, sumando el peso de cada carga en la pila

        double suma = 0;// Variable para acumular la suma del peso de las cargas en la zona del barco

        for (Carga c : pila) {// Recorrer cada carga en la pila de cargas en la zona del barco para sumar su peso al total
            suma += c.getPeso();// Sumar el peso de cada carga al total acumulado en la variable suma
        }

        return suma;// Retornar el peso total de las cargas en la zona del barco después de sumar el peso de cada carga en la pila
    }

    public int cantidadContenedores() {// Método para obtener la cantidad de cargas (contenedores) en la zona del barco, retornando el tamaño de la pila de cargas
        return pila.size();// Retornar la cantidad de cargas (contenedores) en la zona del barco, que corresponde al tamaño de la pila de cargas
    }

    public Stack<Carga> getPila() {// Método para obtener la pila de cargas en la zona del barco, retornando la referencia a la pila de cargas
        return pila;
    }
}
