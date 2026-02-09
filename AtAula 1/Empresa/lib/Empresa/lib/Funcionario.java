package Empresa.lib;

public abstract class Funcionario extends Pessoa implements Departamento {

    private double salarioBase;
    private String nomeDepartamento;

    public Funcionario(String nome, String cpf, double salarioBase, String nomeDepartamento) {
        super(nome, cpf);
        if (salarioBase <= 0) {
            throw new IllegalArgumentException("Salário base deve ser positivo");
        }
        if (nomeDepartamento == null || nomeDepartamento.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome do departamento não pode ser nulo ou vazio");
        }
        this.salarioBase = salarioBase;
        this.nomeDepartamento = nomeDepartamento;
    }

    public double getSalarioBase() {
        return salarioBase;
    }

    public void setSalarioBase(double salarioBase) {
        if (salarioBase <= 0) {
            throw new IllegalArgumentException("Salário base deve ser positivo");
        }
        this.salarioBase = salarioBase;
    }

    @Override
    public String getNomeDepartamento() {
        return nomeDepartamento;
    }

    @Override
    public void setNomeDepartamento(String nomeDepartamento) {
        if (nomeDepartamento == null || nomeDepartamento.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome do departamento não pode ser nulo ou vazio");
        }
        this.nomeDepartamento = nomeDepartamento;
    }

    public abstract double calcSalario();
    public abstract double comissao();
}