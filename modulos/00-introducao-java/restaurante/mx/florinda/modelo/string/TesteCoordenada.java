package restaurante.mx.florinda.modelo.string;

public class TesteCoordenada {
    void main() {
        Coordenada p1 = new Coordenada(0, 0);
        Coordenada p2 = new Coordenada(3, 4);

        IO.println("Distância entre (0,0) e (3,4): " + p1.distancia(p2));
        // O resultado deve ser 5.0 (o clássico triângulo 3-4-5)

        // Se você tentar fazer: p1.x = 10; vai dar erro de compilação.
        // Isso é o encapsulamento com final funcionando!
    }
}
