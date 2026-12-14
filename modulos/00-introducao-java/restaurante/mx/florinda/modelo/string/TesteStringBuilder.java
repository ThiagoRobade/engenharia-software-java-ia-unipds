package restaurante.mx.florinda.modelo.string;

public class TesteStringBuilder {
    void main() {
        // --- 1. IMUTABILIDADE ---
        String nome = "Refresco do Chaves";
        IO.println("Original: " + nome);
        IO.println("Maiúsculas: " + nome.toUpperCase()); // Cria novo objeto
        IO.println("Original depois: " + nome); // Continua igual! A String é imutável.

        // --- 2. PERFORMANCE: String vs StringBuilder ---
        IO.println("\n--- Teste de Performance (100.000 iterações) ---");

        // Teste com String (+)
        long inicio = System.currentTimeMillis();
        String texto = "";
        for (int i = 0; i < 100_000; i++) {
            texto += i + " ";
        }
        long fim = System.currentTimeMillis();
        IO.println("Tempo com String (+): " + (fim - inicio) + " ms");

        // Teste com StringBuilder
        long inicioSB = System.currentTimeMillis();
        StringBuilder builder = new StringBuilder();
        for (int i = 0; i < 100_000; i++) {
            builder.append(i).append(" ");
        }
        long fimSB = System.currentTimeMillis();
        IO.println("Tempo com StringBuilder: " + (fimSB - inicioSB) + " ms");

        // --- 3. MODIFICADOR FINAL ---
        IO.println("\n--- Teste do final ---");
        final int constante = 10;
        IO.println("Valor de uma variável final: " + constante);
        // constante = 20; // Se você descomentar essa linha, o IntelliJ vai reclamar!
    }
}
