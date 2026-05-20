public class Normal extends Carga {

    public Normal(String codigo, double peso) {// Constructor para inicializar el código y el peso de la carga normal, llamando al constructor de la clase base Carga
        super(codigo, peso); // Llamar al constructor de la clase base Carga para inicializar el código y el peso de la carga normal
    }

    @Override
    public double calcularCosto() {// Método para calcular el costo de la carga normal, utilizando la fórmula: peso * 10
        return peso * 10;// Calcular el costo de la carga normal utilizando la fórmula: peso * 10
    }
}
