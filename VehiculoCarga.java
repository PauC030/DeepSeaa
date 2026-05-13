public class VehiculoCarga {
    private String placa;

    public VehiculoCarga(String placa) {
        this.placa = placa;
    }

    public String getPlaca() {
        return placa;
    }

    @Override
    public String toString() {
        return "Camion -> " + placa;
    }
}
