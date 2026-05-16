import java.util.Scanner;
public class Merc {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
       System.out.println("=====Sistema de Mercado====");
       //Produto
       System.out.println("Digite o nome do produto");
       String produto = scanner.nextLine();
       //Preço
       System.out.println("Digite o preço do Produto");
       double preco = scanner.nextDouble();
       scanner.nextLine();
       System.out.println("Digite a quantidade");
       int quantidade = scanner.nextInt();
       //Calculo total
       double total = preco * quantidade;


       //Variável de desconto 
       double desconto = 0 ;
       //Regra do desconto
       if(total >= 100) {
        desconto = total * 0.10;
       } 
       // Valor Final 
       double valorFinal = total -desconto;
        
       System.out.println("/n===== RESUMO DA COMPRA ======");

       System.out.println("Produto" + produto);
       System.out.println("Preço: R$ " + preco);
       System.out.println("Quantidade: " + quantidade);

       System.out.println("Total sem desconto: R$ " + total);
       System.out.println("Desconto:"  + desconto);

       System.out.println("Valor Final: R$ " + valorFinal);

       System.err.println("===============");
       scanner.close();



        
    }
    
}

