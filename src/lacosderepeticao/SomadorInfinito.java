package lacosderepeticao;
import java.util.Scanner; import java.util.List; import java.util.ArrayList;

public class SomadorInfinito {
    public static void main(String[] args) {
        Scanner scanner;
        scanner=new Scanner(System.in);

        List<Double> listaNumerosDigitados = new ArrayList<>();

        double numeroAtual = 0;
        double somaAtual = 0;
        double mediaAtual = 0;

        while(numeroAtual >= 0){
            System.out.println("Digite um número: ");
            numeroAtual = scanner.nextDouble();

            if(numeroAtual >= 0){
                listaNumerosDigitados.add(numeroAtual);
            }
         }

        for (double n : listaNumerosDigitados) {
            somaAtual += n;
        }

        mediaAtual = somaAtual/listaNumerosDigitados.size();

        System.out.println("Soma de todos os números positivos: " + somaAtual + "\n Média de todos os números: " + mediaAtual);


    }
}
