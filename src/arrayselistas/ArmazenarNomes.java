package arrayselistas;
import java.util.Scanner;
// import java.util.List; import java.util.ArrayList;

// Armazenar 5 nomes e imprimir.

public class ArmazenarNomes {
    public static void main(String[] args) throws InterruptedException{
        Scanner scanner;
        scanner = new Scanner(System.in);

        String[] listaNomes = new String[5];

        System.out.println("Bem vinde! Vamos começar?");
        Thread.sleep(2000);

        for (int i = 0; i < listaNomes.length; i++){
            System.out.println("Digite o nome " + (i+1) + ": ");
            listaNomes[i] = scanner.nextLine();
        }
        for (String nome : listaNomes){
            System.out.println(nome);
        }
    }
}
