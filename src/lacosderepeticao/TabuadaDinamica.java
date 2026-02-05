package lacosderepeticao;
import java.util.Scanner;

public class TabuadaDinamica {
    public static void main(String[] args) {
        Scanner scanner;
        scanner=new Scanner(System.in);

        System.out.println("Digite o número que você quer saber a tabuada: ");
        double escolhaNumero = scanner.nextDouble();

        for(int i = 1; i<11; i++){
            double calculo = escolhaNumero * i;
            System.out.println(escolhaNumero + " x " + i + " = " + calculo);
        }
    }
}

