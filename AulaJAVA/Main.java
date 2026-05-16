import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //   System.out.println("Olá, Mundo!");
        //   System.out.println("Atalho - sysout");
        //   String nome = "Alberto";
        //   int idade = 17 ;
        //   double altura = 1.60;
        //   boolean aluno = true;

        //   System.out.println(nome);
        //   System.out.println(idade);
        //   System.out.println(altura);
        //   System.out.println(aluno);
        Scanner scanner = new Scanner(System.in);

        // // Variáveis fixas (agora vamos usá-las para sumir o aviso!)
        // String nomeFixo = "Alberto";
        // int idadeFixa = 17;
        // double alturaFixa = 1.60;
        // boolean alunoFixo = false;

        // // Exibindo os dados fixos na tela
        // System.out.println("Dados do sistema: " + nomeFixo + ", " + idadeFixa + " anos, Altura: " + alturaFixa + ", Aluno: " + alunoFixo);
        // System.out.println("--------------------------------------------------");

        // // Parte 2: Interação com o usuário
        // System.out.println("Digite seu nome:");
        // String nome = scanner.nextLine();

        // System.out.println("Digite sua idade:");
        // int idade = scanner.nextInt(); 
        
        // scanner.nextLine(); // Consumir a quebra de linha

        // System.out.println("Digite sua cidade:");
        // String cidade = scanner.nextLine();

        // // Exibe o resultado final
        // System.out.println("Meu nome é " + nome + ". Tenho " + idade + " anos de idade e moro em " + cidade);
        System.out.println("Digite sua idade");
        int idade = scanner.nextInt();
        if (idade >= 18) {
            System.out.println("Maior de Idade");
        } else {
            System.out.println("Menor de Idade");
        }
        scanner.close();
    }
}
