public class ContaCorrente extends Conta 
{
   private double limite;  

   public ContaCorrente(){}

    public ContaCorrente(int agencia, int Conta, double saldo, double limite) 
    {
        super(agencia, Conta, saldo);
        this.limite= limite;
    }

    public void atualizarLimite(double limite)
    {   if(limite>=0)
        {
            this.limite= limite;
        }
    }    

    @Override
    public String toString ()
    {
        return super.toString()+"\nLimite: R$"+limite;
    }

    public double definirLimite()
    {
        return limite;
    }

    public double saldoTotal()
    {
        return getSaldo() + limite;
    }
}
