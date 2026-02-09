package Empresa.lib;

public class Secretario extends Funcionario {

    public Secretario(String nome, String cpf, double salarioBase, String departamento) {
        super(nome, cpf, salarioBase, departamento);
    }

    @Override
    public double calcSalario() {

        return getSalarioBase();
    }

    @Override
    public double comissao() {
        return 0.0;
    }
}