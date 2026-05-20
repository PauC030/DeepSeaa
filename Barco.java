public class Barco {

    private ZonaBarco[][] matriz; // Matriz de objetos ZonaBarco para representar el barco

    public Barco() { // Constructor para inicializar la matriz de ZonaBarco

        matriz = new ZonaBarco[5][5]; // Crear una matriz de 5x5 para representar el barco

        for (int i = 0; i < 5; i++) {

            for (int j = 0; j < 5; j++) {

                matriz[i][j] = new ZonaBarco(); // Inicializar cada celda de la matriz con un objeto ZonaBarco
            }
        }
    }

    public ZonaBarco[][] getMatriz() {
        return matriz;
    }// Método para obtener la matriz de ZonaBarco
}