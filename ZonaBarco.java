import java.util.Stack;

public class ZonaBarco {

    private Stack<Carga> pila;

    public ZonaBarco() {
        pila = new Stack<>();
    }

    public void agregarCarga(Carga c) {

        if (pila.size() < 5) {
            pila.push(c);
        } else {
            System.out.println("La pila ya esta llena");
        }
    }

    public Carga retirarCarga() {

        if (!pila.isEmpty()) {
            return pila.pop();
        }

        return null;
    }

    public double calcularPesoZona() {

        double suma = 0;

        for (Carga c : pila) {
            suma += c.getPeso();
        }

        return suma;
    }

    public int cantidadContenedores() {
        return pila.size();
    }

    public Stack<Carga> getPila() {
        return pila;
    }
}
