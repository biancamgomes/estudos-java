package lacosderepeticao;
import java.util.Scanner; import java.util.List; import java.util.ArrayList; import java.util.Collections;

public class LocalizadorDeMaiorEMenor {
    public static void main(String[] args) {
        Scanner scanner;
        scanner=new Scanner(System.in);

        List<Double> listaPreco = new ArrayList<>();
        double precoProduto;

        // Lógica apenas para pegar o preço e colocar na lista.
        for (int i=1; i < 7; i++){
            System.out.println("Digite o preço do produto " + i + ":");
            precoProduto = scanner.nextDouble();
            listaPreco.add(precoProduto);
        }
        // Lógica apenas para percorrer a lista e ver qual é o menor e o maior
        double maior = Collections.max(listaPreco);
        double menor = Collections.min(listaPreco);

        System.out.println("Maior valor: " + maior);
        System.out.println("Menor valor: "+ menor);

        }
    }
