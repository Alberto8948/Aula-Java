import java.util.Scanner;
public class Cad {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("==== SISTEMA DE CADASTRO ===");

        System.out.println("Digite seu nome completo:");
        String nome = scanner.nextLine();

        System.out.println("Digite sua idade");
        int idade = scanner.nextInt();
        scanner.nextLine();


        System.out.println("Digite sua cidade:");
        String cidade = scanner.nextLine();
        System.out.println("Digite seu curso:");
        String curso = scanner.nextLine();
        System.out.println("Digite sua nota:");
        double nota = scanner.nextDouble();
       

        System.out.println("/n==== Resultado ===");

       System.out.println("Nome:" + nome);
       System.out.println("Idade:" + idade);
       System.out.println("Cidade:" + cidade);
       System.out.println("Curso:" + curso);
       System.out.println("Nota:" + nota);

        if (idade >=18) {
            System.out.println("Status: Maior de idade");

        } else {
            System.out.println("Status: Menor de idade");
        }

            if (nota >=7.0) {
            System.out.println("Status: Sua nota está Vermelha");

        } 
            else  {
            System.out.println("Status: Sua nota está Azul");

        } 
        System.out.println("==================");
        scanner.close();
    
    }
}