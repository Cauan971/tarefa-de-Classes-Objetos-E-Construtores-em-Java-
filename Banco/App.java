public class App {
    public static void main(String[] args) {
        // Criando uma conta bancária
        ContaBancaria conta = new ContaBancaria("João Lukas", "12345-6");

        // Realizando depósitos
        conta.depositar(500.0);
        conta.depositar(200.0);

        // Realizando saques
        conta.sacar(100.0);
        conta.sacar(700.0); // Tentativa de saque maior que o saldo

        // Imprimindo o resultado final da conta
        System.out.println(conta);
    }
}
