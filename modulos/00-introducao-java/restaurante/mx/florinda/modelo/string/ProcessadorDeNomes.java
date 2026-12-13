package restaurante.mx.florinda.modelo.string;

public class ProcessadorDeNomes {
    void main() {
        String nomeCompleto = IO.readln("Digite seu nome completo: ");

        String[] partes = nomeCompleto.split(" ");

        if (partes.length > 1) {
            String primeiroNome = partes[0];
            String ultimoNome = partes[partes.length - 1];

            IO.println("Olá, " + primeiroNome + " " + ultimoNome + "!");
        } else {
            IO.println("Olá, " + nomeCompleto + "!");
        }
    }
}
