public class Inflamable extends Carga {

    public Inflamable(String codigo, double peso) {
        super(codigo, peso);// Llamar al constructor de la clase base Carga para inicializar el código y el peso de la carga inflamable
    }

    @Override
    public double calcularCosto() {
        return (peso * 15) + 800;// Calcular el costo de la carga inflamable utilizando la fórmula: (peso * 15) + 800
    }
}
