public class Main
{

    public static void main(String[] args) 
    {
        ContaCorrente cc3 = new ContaCorrente(1, 3, 9000.00, 1000.00);         
        
        cc3.atualizarLimite(1500);
        
        
        System.out.println("O limite da conta 3 é:"+ cc3.definirLimite()+"\nE o saldo da conta 3 é:"+ cc3.ObterSaldo());
        System.out.println("Saldo total:"+ cc3.saldoTotal());
    
        cc3.debitar(10000);

        //System.out.println("Saldo total após saque:"+ cc3.saldoTotal());
    }
}