public class SistemaBanco
{
    public static void main(String args[]){
        Cliente cliente1 = new Cliente ("Ana Maria", "123.456.789-00");
        Cliente cliente2 = new Cliente ("João Jose", "987.654.321-00");
        
        ContaBancaria conta1 = new ContaBancaria ("1010-1", 500, cliente1);
        ContaBancaria conta2 = new ContaBancaria ("1010-2", 150, cliente2);
    
        cliente1.exibirDados();
        cliente2.exibirDados();
        
        cliente1.exibirDados();
        cliente2.exibirDados();
        
        conta1.depositar(500);
        conta2.sacar(50);
        
        System.out.println("Atualização");
        conta1.exibirDados();
        conta2.exibirDados(); 
            
    }
}