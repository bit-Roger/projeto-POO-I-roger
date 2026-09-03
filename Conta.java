public class Conta 
{
    private int agencia, numero;
    private double saldo;

    public Conta(int agencia, int numero) 
    {
        this.agencia = agencia;
        this.numero = numero;
    }

    public Conta(int agencia, int numero, double saldo) 
    {
        this.agencia = agencia;
        this.numero = numero;
        this.saldo = Math.max(0.0, saldo);    
    }
    
    public double ObterSaldo()
    {
        return this.saldo;
    }

    @Override
    public String toString() 
    {
        return "Conta{" + "agencia=" + agencia + ", numero=" + numero + ", saldo=" + saldo + '}';
    }
   
    void creditar(double valor)
    {
        this.saldo+= valor;
    }

    boolean debitar(double valor)
    {
        if(valor >0 && valor <= saldo)
        {
            saldo = saldo - valor;
            return true;
        }
        else if(valor <= saldoTotal())  
        {   
            saldo = saldo - valor;
            return true;
        }
        else
        {
            System.out.println("Saldo insuficiente!");
            return false;
        }
    }

    boolean tranferir (double valor,Conta contaDestino){
       if (debitar(valor)){
           contaDestino.creditar(valor);
       }else{
           System.out.println("Operacao negada.");
       }
        return false;
        
       
    }
}