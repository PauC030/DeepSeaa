public class Movimiento {

    private String descripcion;

    public Movimiento(String descripcion) {
        this.descripcion = descripcion;
    }

    @Override
    public String toString() {
        return descripcion;
    }
}