package lacosderepeticao;
import java.util.Scanner;

public class ValidacaoDeDados {
    public static void main(String[] args) {
        Scanner scanner;
        scanner = new Scanner(System.in);

        int nota;

        do {
            System.out.println("Digite uma nota de 0 a 10 referente ao nosso atendimento: ");
            nota= scanner.nextInt();
        }while(nota <0 || nota > 10);
        System.out.println("Obrigado pela sua nota");

    }
}
