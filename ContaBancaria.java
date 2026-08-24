public class ContaBancaria
{
    private String numeroConta; 
    private double saldo;
    private Cliente titular;    

    public ContaBancaria(String numeroConta,double saldo,Cliente titular)
    {
       this.numeroConta = numeroConta;
       this.saldo = saldo;
       this.titular = titular;
    }

    public String getNumeroConta() {
        return this.numeroConta;
    }

    public void setNumeroConta(String numeroConta) {
        this.numeroConta = numeroConta;
    }

    public double getSaldo() {
        return this.saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public Cliente getTitular() {
        return this.titular;
    }

    public void setTitular(Cliente titular) {
        this.titular = titular;
    }
     
    public void depositar(double valor) {
        this.saldo += valor;
    }
    
    public void sacar(double valor) {
      if (valor <= saldo){
          this.saldo -= valor;
      }
      else{
          System.out.println("Saldo negativo");
      }
    }

    public void exibirDados() {
        System.out.println("Número da Conta: " + this.numeroConta);
        System.out.println("Saldo Atual: R$ " + this.saldo);
        System.out.println("Nome do Titular: " + this.titular.getNome());
    
    }
}