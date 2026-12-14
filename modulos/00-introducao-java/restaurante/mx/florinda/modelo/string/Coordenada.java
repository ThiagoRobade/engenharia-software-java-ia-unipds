package restaurante.mx.florinda.modelo.string;

public class Coordenada {
    // Atributos private e final = imutáveis após a criação
    private final double x;
    private final double y;

    public Coordenada(double x, double y) {
        this.x = x;
        this.y = y;
    }

    // Apenas getters, sem setters! (Isso garante a imutabilidade)
    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    /** Calcula a distância euclidiana entre esta coordenada e outra. */
    public double distancia(Coordenada outra) {
        double dx = this.x - outra.x;
        double dy = this.y - outra.y;
        return Math.sqrt((dx * dx) + (dy * dy));
    }
}
