package empresa.rh;

import empresa.funcionario.Funcionario;

public class Gerente extends Funcionario {

    public Gerente(double salario) {
        // Chamando o construtor protected da classe mãe
        super(salario);
    }

    // Método para calcular o bônus de 15%
    public double calculaBonus() {
        return this.salario * 0.15;
    }
}
