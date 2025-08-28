public class CaixaEletronico {
    public static void main(String[] args) {

        System.out.println("Caixa Eletronico");
        ContaBancaria itau = new ContaBancaria();
        itau.depositar(100);
        itau.depositar(100);
        itau.sacar(201);
        System.out.println("Saldo = " + itau.retornaSaldo());

        var sicredi = new ContaBancaria();
        sicredi.depositar(5000);
        System.out.println("Saldo = " + sicredi.retornaSaldo());
    }
}
