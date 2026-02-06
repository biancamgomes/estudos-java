package arrayselistas;
import java.util.Scanner;

public class Dobro {
    public static void main(String[] args) {
        Scanner scanner;
        scanner=new Scanner(System.in);

        int[] numeros = new int[5];

        for(int i=0; i < numeros.length; i++ ){
            System.out.println("Digite o número "+ (i +1) + ":");
            numeros[i] = scanner.nextInt();
        }
        for (int i=0; i < numeros.length; i++){
            int dobro = numeros[i] * 2;
            System.out.println("O dobro do número " + numeros[i] + " é: "+ dobro);
        }
    }
}
