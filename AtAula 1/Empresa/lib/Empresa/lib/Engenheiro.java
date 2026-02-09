package Empresa.lib;
public class Engenheiro extends Funcionario {

    private double valorProjetos;

    public Engenheiro(String nome, String cpf, double salarioBase,
                      String departamento, double valorProjetos) {
        super(nome, cpf, salarioBase, departamento);
        this.valorProjetos = valorProjetos;
    }

    public double getValorProjetos() {
        return valorProjetos;
    }

    public void setValorProjetos(double valorProjetos) {
        this.valorProjetos = valorProjetos;
    }

    @Override
    public double comissao() {
        // Exemplo: 10% sobre o total de projetos
        return valorProjetos * 0.10;
    }

    @Override
    public double calcSalario() {
        return getSalarioBase() + comissao();
    }
}