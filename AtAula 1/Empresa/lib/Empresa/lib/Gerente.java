
package Empresa.lib;
public class Gerente extends Funcionario implements Autenticavel {

    private String usuario;
    private String senha;

    public Gerente(String nome, String cpf, double salarioBase,
                   String departamento, String usuario, String senha) {
        super(nome, cpf, salarioBase, departamento);
        this.usuario = usuario;
        this.senha = senha;
    }

    @Override
    public double comissao() {
        // Exemplo: 10% do salário base
        return getSalarioBase() * 0.10;
    }

    @Override
    public double calcSalario() {
        return getSalarioBase() + comissao();
    }

    @Override
    public boolean login(String usuario, String senha) {
        return this.usuario.equals(usuario) && this.senha.equals(senha);
    }
}