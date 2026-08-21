public class ContaCorrente extends Conta 
{
   private double limite;  

   public ContaCorrente(){}

    public ContaCorrente(int agencia, int Conta, double saldo, double limite) {
        super(agencia, Conta, saldo);
        this.limite= limite;
    }

    public double getContaCorrente()
    {return limite;}

    public double setContaCorrente()
    {return limite;}







}
