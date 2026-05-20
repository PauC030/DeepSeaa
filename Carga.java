public abstract class Carga {

    protected String codigo;
    protected double peso; 

    public Carga(String codigo, double peso) {

        this.codigo = codigo;// Asignar el código de la carga

        if (peso < 0) {// Validar que el peso no sea negativo
            this.peso = 0;// Si el peso es negativo, asignar 0 para evitar valores inválidos
        } else {// Si el peso es válido, asignarlo a la variable de instancia
            this.peso = peso;// Asignar el peso de la carga
        }
    }

    public String getCodigo() {
    return codigo;// Método para obtener el código de la carga
    }

    public double getPeso() {
        return peso;// Método para obtener el peso de la carga
    }

    public abstract double calcularCosto();// Método abstracto para calcular el costo de la carga, que debe ser implementado por las subclases

    @Override
    public String toString() {
        return codigo + " | Peso: " + peso;// Método para representar la carga como una cadena de texto, mostrando el código y el peso
    }
}
