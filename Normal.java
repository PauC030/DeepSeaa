public class Normal extends Carga {

    public Normal(String codigo, double peso) {
        super(codigo, peso);
    }

    @Override
    public double calcularCosto() {
        return peso * 10;
    }
}
