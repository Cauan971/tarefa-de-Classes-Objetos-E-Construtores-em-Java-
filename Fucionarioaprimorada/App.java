public class App {
    public static void main(String[] args) {
        Funcionario funcionario1 = new Funcionario("Gabi", 3000.0);
        Funcionario funcionario2 = new Funcionario("Senai", 3500.0);

        System.out.println(funcionario1.getNome() + " ganha mais que " + funcionario2.getNome() + "? " + funcionario1.ganhaMais(funcionario2));
}}
