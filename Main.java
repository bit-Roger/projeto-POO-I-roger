public class Main
{

    public static void main(String[] args) 
    {
        Conta c1 = new Conta(1,1,1000.00);
        Conta c2 = new Conta(1,2,1000.00);
        ContaCorrente cc3 = new ContaCorrente(1, 3, 9000.00, 40000.00);         
        c1.creditar(800);
        c2.debitar(350);
        cc3.debitar(41000);
        
        System.out.println("O saldo da conta 1 é:"+ c1.ObterSaldo());
        System.out.println("O saldo da conta 2 é:"+ c2.ObterSaldo());
        System.out.println("O limite da conta 3 é:"+ cc3.definirLimite()+"\nE o saldo da conta 3 é:"+ cc3.ObterSaldo());
        System.out.println("Juntos são:"+ cc3.saldoTotal());
    }
}
