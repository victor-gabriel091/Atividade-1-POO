public class ProjetoBanco {
    public static void main(String[] args) {
        ContaBancaria conta1 = new ContaBancaria();
        conta1.numeroConta = "1111-1";
        conta1.titular = "Victor";
        conta1.saldo = 100.0;

        ContaBancaria conta2 = new ContaBancaria();
        conta2.numeroConta = "2222-2";
        conta2.titular = "Ana";
        conta2.saldo = 50.0;

        conta1.depositar(200);
        conta1.sacar(50);
        conta1.consultarSaldo();

        conta2.depositar(100);
        conta2.sacar(200); 
        conta2.consultarSaldo();
    }
}