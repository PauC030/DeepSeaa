public class Refrigerada extends Carga {

    public Refrigerada(String codigo, double peso) {
        super(codigo, peso);
    }

    @Override
    public double calcularCosto() {
        return (peso * 12) + 300;
    }
}
