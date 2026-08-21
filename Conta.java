public class Conta 
{
    private int agencia, numero;
    private double saldo;

    public Conta(){}

    public int getAgencia() 
    {
        return agencia;
    }

    public int getNumero() 
    {
        return numero;
    }

    public double getSaldo() 
    {
        return saldo;
    }

    public void setAgencia(int agencia) 
    {
        this.agencia = agencia;
    }

    public void setNumero(int numero) 
    {
        this.numero = numero;
    }

    public void setSaldo(double saldo) 
    {
        this.saldo = saldo;
    }
    public Conta(int agencia, int numero) 
    {
        this.agencia = agencia;
        this.numero = numero;
    }

    public Conta(int agencia, int numero, double saldo) 
    {
        this.agencia = agencia;
        this.numero = numero;
        this.saldo = saldo;    
    }
    
    // Sobrescreve a função do tostring com o Override
    @Override
    public String toString ()
    {
      return "Conta: \nNumero da Agencia: "+getAgencia()+"\n"
              +"Numero da conta: "+getNumero()+"\n"+ "Saldo: R$"+getSaldo();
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