
void main() {

    double[] precos = {2.99, 3.50, 12.99, 4.99, 2.50, 4.99, 25.90};

    double totalDePrecos = 0.0;
    for (double preco : precos) {
        totalDePrecos += preco;
    }
    IO.println("Soma dos preços: " + totalDePrecos);

    double precoLimite = 10.0;
    for (double preco : precos) {
        if (preco > precoLimite) {
            IO.println("Primeiro preço maior que 10: " + preco);
            break;
        }
    }
}