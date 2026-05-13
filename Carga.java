public abstract class Carga {

    protected String codigo;
    protected double peso;

    public Carga(String codigo, double peso) {

        this.codigo = codigo;

        if (peso < 0) {
            this.peso = 0;
        } else {
            this.peso = peso;
        }
    }

    public String getCodigo() {
        return codigo;
    }

    public double getPeso() {
        return peso;
    }

    public abstract double calcularCosto();

    @Override
    public String toString() {
        return codigo + " | Peso: " + peso;
    }
}
