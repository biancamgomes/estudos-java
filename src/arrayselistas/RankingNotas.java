package arrayselistas;
import java.util.Scanner;

/* 1. Peça ao usuário quantas notas ele quer digitar.
2. Crie um Array com esse tamanho exato.
3. Depois de preencher, use um laço para calcular a média. */


public class RankingNotas {
    public static void main(String[] args) throws InterruptedException{
        Scanner scanner;
        scanner=new Scanner(System.in);

        System.out.println("Bem vinde. Irei calcular a média das suas notas");
        Thread.sleep(1000);
        System.out.println("Digite quantas notas deseja digitar: ");
        int numeroDeNotasUsuario = scanner.nextInt();
        numeroDeNotasUsuario = numeroDeNotasUsuario + 1;

        scanner.nextLine();

        double[] notas = new double[numeroDeNotasUsuario];
        double somaTotal = 0;

        for (int i = 0; i < numeroDeNotasUsuario; i++){
            System.out.println("Digite a nota " + (i + 1) + ":");
            notas[i] = scanner.nextDouble();
            somaTotal += notas [i];
        }
        double media = somaTotal/notas.length;
        System.out.println("A média é: " + media);
    }
}
