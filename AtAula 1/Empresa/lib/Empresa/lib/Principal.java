package Empresa.lib;

public class Principal {
    
    public static void main(String[] args) {

        Secretario sec = new Secretario("Ana", "111.111.111-11", 2000.0, "Administrativo");
        Engenheiro eng = new Engenheiro("Bruno", "222.222.222-22", 5000.0, "Engenharia", 30000.0);
        Diretor dir = new Diretor("Carlos", "333.333.333-33", 8000.0, "Diretoria", "carlos", "123", 2000.0);
        Gerente ger = new Gerente("Daniela", "444.444.444-44", 6000.0, "Vendas", "daniela", "abc");
        Cliente cli = new Cliente("Eduardo", "555.555.555-55", "eduardo", "xyz");

        System.out.println("--- Funcionários ---");
        System.out.println(sec + " | Salário: " + sec.calcSalario());
        System.out.println(eng + " | Salário: " + eng.calcSalario());
        System.out.println(dir + " | Salário: " + dir.calcSalario());
        System.out.println(ger + " | Salário: " + ger.calcSalario());

        System.out.println("\n--- Teste de Login ---");
        System.out.println("Login diretor: " + dir.login("carlos", "123"));
        System.out.println("Login gerente: " + ger.login("daniela", "abc"));
        System.out.println("Login cliente: " + cli.login("eduardo", "xyz"));
    }
}