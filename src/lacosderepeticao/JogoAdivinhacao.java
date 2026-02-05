package lacosderepeticao;
import java.util.Random;
import java.util.Scanner;

public class JogoAdivinhacao {
    public static void main(String[] args) throws InterruptedException{
        Scanner scanner;
        scanner=new Scanner(System.in);
        Random random;
        random=new Random();

        int numeroComputador = random.nextInt(5);

        //introdução
        System.out.println("Olá, usuário!");
        Thread.sleep(3000);
        System.out.println("Eu DUVIDO que você consiga adivinhar o número que eu estou pensando...");
        Thread.sleep(2000);
        System.out.println("Como sou boazinha, irei te dar uma dica: ");
        Thread.sleep(3000);
        System.out.println("É entre 0 e 5");
        Thread.sleep(2000);
        System.out.println("Preparade? ;)");
        Thread.sleep(2000);

       for (int i= numeroComputador; i >=0; i++){
           System.out.println("Digite agora a sua APOSTA: ");
           int numeroUsuario = scanner.nextInt();

           if (numeroUsuario != numeroComputador){
               System.out.println("Vish, errou...");
           } else {
               System.out.println("Acertou!!! Não esperava, barbarizou total");
           break;
           }
       }

    }
}
