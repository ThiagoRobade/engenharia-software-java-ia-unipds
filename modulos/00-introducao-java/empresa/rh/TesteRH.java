package empresa.rh;

import empresa.funcionario.Funcionario;

public class TesteRH {
    void main() {
        // Criando um Gerente (que herda de Funcionario)
        Gerente chefe = new Gerente(5000.0);

        IO.println("Bônus do gerente: R$ " + chefe.calculaBonus());

        // Tentar fazer isso aqui vai dar erro (se estivermos em outro pacote):
        // Funcionario f = new Funcionario(3000.0); // ERRO! Construtor protected
    }
}
