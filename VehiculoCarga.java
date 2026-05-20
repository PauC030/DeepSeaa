public class VehiculoCarga {
    private String placa;// Variable para almacenar la placa del vehículo de carga

    public VehiculoCarga(String placa) { // Constructor para inicializar la placa del vehículo de carga
        this.placa = placa;// Inicializar la placa del vehículo de carga con el valor proporcionado al crear una instancia de VehiculoCarga
    }

    public String getPlaca() { // Método para obtener la placa del vehículo de carga
        return placa;// Retornar la placa del vehículo de carga
    }

    @Override
    public String toString() { // Método para representar el vehículo de carga como una cadena de texto, mostrando su placa
        return "Camion -> " + placa; // Retornar una representación en cadena del vehículo de carga, indicando que es un camión y mostrando su placa
    }
}
