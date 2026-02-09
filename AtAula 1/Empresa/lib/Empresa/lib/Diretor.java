package Empresa.lib;

import java.util.Objects;

public class Diretor extends Funcionario implements Autenticavel {

    private static final double COMMISSION_RATE = 0.20;
    
    private String usuario;
    private String senha;
    private double bonus;

    public Diretor(String nome, String cpf, double salarioBase,
                   String departamento, String usuario, String senha, double bonus) {
        super(nome, cpf, salarioBase, departamento);
        if (usuario == null || usuario.trim().isEmpty()) {
            throw new IllegalArgumentException("Usuário não pode ser nulo ou vazio");
        }
        if (senha == null || senha.trim().isEmpty()) {
            throw new IllegalArgumentException("Senha não pode ser nula ou vazia");
        }
        this.usuario = usuario;
        this.senha = senha;
        this.bonus = bonus;
    }

    @Override
    public double comissao() {
        return getSalarioBase() * COMMISSION_RATE;
    }

    @Override
    public double calcSalario() {
        return getSalarioBase() + comissao() + bonus;
    }

    @Override
    public boolean login(String usuario, String senha) {
        return Objects.equals(this.usuario, usuario) && Objects.equals(this.senha, senha);
    }
}