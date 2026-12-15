
void main() {

    double[] notas = {8.5, 9.0, 7.2, 6.0, 10.0};
    double soma = 0.0;

    for (int i = 0; i < notas.length; i++) {
        soma += notas[i];
    }

    double media = soma / notas.length;
    IO.println("A média do aluno é: " + media);
}