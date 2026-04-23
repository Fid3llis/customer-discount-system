package estudopprova2;

import java.util.Scanner;

public class Exercicio2 {

	public static void main(String[] args) {
		
		Scanner teclado = new Scanner(System.in);
		
		System.out.println("Digite o valor da compra: ");
		double valor = teclado.nextDouble();
		System.out.println("R$ "+ valor);
		
		System.out.println("Tipo de cliente: ");
		System.out.println("1 → Comum");
		System.out.println("2 → VIP");
		System.out.println("3 → Funcionário");
		int cliente = teclado.nextInt();

        System.out.println("Forma de pagamento: ");
        System.out.println("1 → Dinheiro");
		System.out.println("2 → Cartão");
        int pagamento = teclado.nextInt();
        
        
        
        
         if (cliente == 1 && pagamento == 1) {
        if (valor	<= 100) {
        	System.out.println("Tipo: comum");
        	System.out.println("Pagamento em dinheiro");
        	System.out.println("Desconto total: 5%");
        	double vtotal = valor - (valor*0.05);
        	System.out.println("Valor final: "+ vtotal);
        	
        } else if (valor <= 500) {
        	System.out.println("Tipo: comum");
        	System.out.println("Pagamento em dinheiro");
        	System.out.println("Desconto total: 15%");
        	double vtotal1 = valor - (valor*0.15);
        	System.out.println("Valor final: "+ vtotal1);
        }
        
         else if (valor > 500) {
        	System.out.println("Tipo: comum");
        	System.out.println("Pagamento em dinheiro");
        	System.out.println("Desconto total: 20%");
        	double vtotal2 = valor - (valor*0.20);
        	System.out.println("Valor final: "+ vtotal2);
         }
        }
         
         
         
         
         
         else if(cliente == 1 && pagamento == 2) {
        	 if (valor	<= 100) {
        	System.out.println("Tipo: comum");
        	System.out.println("Pagamento no cartao");
        	System.out.println("Desconto total: 0%");
        	double vtotal3 = valor - (valor*0.00);
        	System.out.println("Valor final: "+ vtotal3);
        	
        } else if (valor <= 500) {
        	System.out.println("Tipo: comum");
        	System.out.println("Pagamento no cartao");
        	System.out.println("Desconto total: 10%");
        	double vtotal4 = valor - (valor*0.10);
        	System.out.println("Valor final: "+ vtotal4);
        }
        
         else if (valor > 500) {
        	System.out.println("Tipo: comum");
        	System.out.println("Pagamento no cartao");
        	System.out.println("Desconto total: 15%");
        	double vtotal5 = valor - (valor*0.15);
        	System.out.println("Valor final: "+ vtotal5);
         }
        
         }
         
         else if (cliente == 2 && pagamento == 1 ) {
        	 System.out.println("Tipo: VIP");
         	System.out.println("Pagamento em dinheiro");
         	System.out.println("Desconto total: 25%");
         	double vtotal6 = valor - (valor*0.25);
         	System.out.println("Valor final: "+ vtotal6);
         }
         
         else if (cliente == 2 && pagamento == 2) {
        	 System.out.println("Tipo: VIP");
          	System.out.println("Pagamento no cartao");
          	System.out.println("Desconto total: 20%");
          	double vtotal7 = valor - (valor*0.20);
          	System.out.println("Valor final: "+ vtotal7);
         }
         
         else if (cliente == 3 && pagamento == 1) {
        	 System.out.println("Tipo: VIP");
          	System.out.println("Pagamento em dinheiro");
          	System.out.println("Desconto total: 35%");
          	double vtotal8 = valor - (valor*0.35);
          	System.out.println("Valor final: "+ vtotal8);
         }
         else if (cliente == 3 && pagamento == 2) {
        	 System.out.println("Tipo: VIP");
          	System.out.println("Pagamento no cartao");
          	System.out.println("Desconto total: 30%");
          	double vtotal9 = valor - (valor*0.30);
          	System.out.println("Valor final: "+ vtotal9);
         }
         else {
        	 System.out.println("Tipo de cliente inválido ou tipo de pagamento inválido, por favor tente novamente.");
        	 return;
         }
        }
        }