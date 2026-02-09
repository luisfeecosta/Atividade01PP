
package Empresa.lib;
public class Cliente extends Pessoa implements Autenticavel {

    private String usuario;
    private String senha;

    public Cliente(String nome, String cpf, String usuario, String senha) {
        super(nome, cpf);
        this.usuario = usuario;
        this.senha = senha;
    }

    @Override
    public boolean login(String usuario, String senha) {
        return this.usuario.equals(usuario) && this.senha.equals(senha);
    }
}