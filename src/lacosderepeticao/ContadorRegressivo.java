package lacosderepeticao;
import java.util.Scanner;

public class ContadorRegressivo {
    public static void main(String[] args) {
        Scanner scanner;
        scanner=new Scanner(System.in);

        System.out.println("Digite um número INTEIRO para contagem regressiva: ");
        int n = scanner.nextInt();

        for(int i = n; i >= 0; i--){
            System.out.println(i);
        }
    }
}
