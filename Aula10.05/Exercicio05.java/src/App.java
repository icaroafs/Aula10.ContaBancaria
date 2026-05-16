public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");

        ContaBancaria conta = new ContaBancaria();
        conta.titular = "Icaro Alves";
        conta.numeroConta = "0142-9";
        conta.saldo = 0;

        conta.depositar(1500.00);
        conta.depositar(250.00);
        conta.sacar(300.00);
        conta.exibirExtrato();
    }
}