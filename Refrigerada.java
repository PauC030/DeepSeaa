public class Refrigerada extends Carga {

    public Refrigerada(String codigo, double peso) { // Constructor para inicializar el código y el peso de la carga refrigerada, llamando al constructor de la clase base Carga
        super(codigo, peso);// Llamar al constructor de la clase base Carga para inicializar el código y el peso de la carga refrigerada
    }

    @Override // Método para calcular el costo de la carga refrigerada, utilizando la fórmula: (peso * 12) + 300
    public double calcularCosto() {
        return (peso * 12) + 300; 
    }
}
