public class Barco {

    private ZonaBarco[][] matriz;

    public Barco() {

        matriz = new ZonaBarco[5][5];

        for (int i = 0; i < 5; i++) {

            for (int j = 0; j < 5; j++) {

                matriz[i][j] = new ZonaBarco();
            }
        }
    }

    public ZonaBarco[][] getMatriz() {
        return matriz;
    }
}