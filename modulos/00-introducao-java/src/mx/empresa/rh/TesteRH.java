package src.mx.empresa.rh;

public class TesteRH {
    void main() {
        // Gerente herda de Funcionario e pode acessar seu campo protected.
        Gerente chefe = new Gerente(5000.0);

        IO.println("Bônus do gerente: R$ " + chefe.calculaBonus());
    }
}
