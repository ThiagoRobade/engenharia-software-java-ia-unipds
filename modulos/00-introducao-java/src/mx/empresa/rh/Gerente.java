package src.mx.empresa.rh;

import src.mx.empresa.funcionario.Funcionario;

/** Funcionário especializado que recebe bônus calculado sobre o salário. */
public class Gerente extends Funcionario {

    public Gerente(double salario) {
        // A chamada a super inicializa a parte herdada de Funcionario.
        super(salario);
    }

    /** Calcula o bônus do gerente, correspondente a 15% do salário. */
    public double calculaBonus() {
        return this.salario * 0.15;
    }
}
