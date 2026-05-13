public class Inflamable extends Carga {

    public Inflamable(String codigo, double peso) {
        super(codigo, peso);
    }

    @Override
    public double calcularCosto() {
        return (peso * 15) + 800;
    }
}
