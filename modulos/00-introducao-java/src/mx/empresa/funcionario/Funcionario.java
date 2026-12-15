package src.mx.empresa.funcionario;

/**
 * Representa um funcionário e demonstra o acesso {@code protected} em herança.
 */
public class Funcionario {
    protected double salario;

    /**
     * Inicializa o funcionário com o salário informado.
     *
     * @param salario salário do funcionário
     */
    public Funcionario(double salario) {
        this.salario = salario;
    }
}
