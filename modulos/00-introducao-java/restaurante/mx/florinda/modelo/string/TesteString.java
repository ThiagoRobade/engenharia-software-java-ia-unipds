package restaurante.mx.florinda.modelo.string;

public class TesteString {

    void main() {
        String nomeItem1 = "Refresco do Chaves";

        IO.println("--- Manipulação Básica ---");
        IO.println("Maiúsculas: " + nomeItem1.toUpperCase());
        IO.println("Minúsculas: " + nomeItem1.toLowerCase());
        IO.println("Tamanho: " + nomeItem1.length());

        IO.println("\n--- Acesso e Substituição ---");
        IO.println("Caractere 0: " + nomeItem1.charAt(0));
        IO.println("Substring (0 a 8): " + nomeItem1.substring(0, 8));
        IO.println("Substring (12 até o fim): " + nomeItem1.substring(12));
        IO.println("Substituindo espaço por hífen: " + nomeItem1.toLowerCase().replace(" ", "-"));

        IO.println("\n--- Busca e Divisão ---");
        IO.println("Contém 'Chaves'? " + nomeItem1.contains("Chaves"));
        IO.println("Contém 'chaves' (minúsculo)? " + nomeItem1.contains("chaves"));

        String[] pedacos = nomeItem1.split(" ");
        IO.println("Número de palavras: " + pedacos.length);
        for (String pedaco : pedacos) {
            IO.println(pedaco);
        }

        IO.println("\n--- A Diferença Crucial ---");

        // == compara referências; equals() compara o conteúdo das Strings.
        IO.println("Literais com ==: " + (nomeItem1 == "Refresco do Chaves"));

        String nomeDigitado = IO.readln("Digite 'Refresco do Chaves': ");

        IO.println("Digitado com ==: " + (nomeItem1 == nomeDigitado));
        IO.println("Digitado com .equals(): " + nomeItem1.equals(nomeDigitado));


        IO.println("Digitado com equalsIgnoreCase: " + nomeItem1.equalsIgnoreCase(nomeDigitado));
    }
}
