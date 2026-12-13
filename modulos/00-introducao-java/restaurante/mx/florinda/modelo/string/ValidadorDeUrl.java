package restaurante.mx.florinda.modelo.string;

public class ValidadorDeUrl {
    void main() {
        String url = IO.readln("Digite uma URL: ");

        String urlMinuscula = url.toLowerCase();

        boolean comecaCerto = urlMinuscula.startsWith("http://") || urlMinuscula.startsWith("https://");
        boolean terminaCerto = urlMinuscula.endsWith(".com") || urlMinuscula.endsWith(".com.br");

        if (comecaCerto && terminaCerto) {
            IO.println("URL válida");
        } else {
            IO.println("URL inválida");
        }
    }
}
