public class Movimiento {

    private String descripcion;// Variable para almacenar la descripción del movimiento

    public Movimiento(String descripcion) {
        this.descripcion = descripcion;// Constructor para inicializar la descripción del movimiento
    }

    @Override
    public String toString() {
        return descripcion;// Método para representar el movimiento como una cadena de texto, mostrando la descripción
    }
}