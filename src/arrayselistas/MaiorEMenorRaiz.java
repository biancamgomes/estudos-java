package arrayselistas;
import java.util.Scanner; import java.util.List; import java.util.ArrayList;

public class MaiorEMenorRaiz {
    static void main(String[] args) throws InterruptedException {
        Scanner scanner;
        scanner = new Scanner(System.in);

        List<Double> listaDeNumeros = new ArrayList<>();

        double maior = 0;
        double menor = 0;

        System.out.println("Bem vinde! Vamos começar?");
        Thread.sleep(1000);
        System.out.println("Para SIM digite 1, para NÃO digite 2");
        int escolhaIncial = scanner.nextInt();

        if (escolhaIncial == 1) {
            System.out.println("Perfeito! Então vamos começar. ");
            Thread.sleep(1000);
            System.out.println("Quantos números gostaria de colocar nesse conjunto? ");
            int quantidadeNumeros = scanner.nextInt();

            for (int i = 0; i < quantidadeNumeros; i++) {
                System.out.println("Digite o número " + (i + 1) + ":");
                double numeroConjunto = scanner.nextDouble();
                listaDeNumeros.add(numeroConjunto);

                if(i==0){
                    maior = numeroConjunto;
                    menor = numeroConjunto;
                } else {
                    if(numeroConjunto > maior){
                        maior = numeroConjunto;
                    }
                    if(numeroConjunto < menor){
                        menor = numeroConjunto;
                    }
                }
            }

        }
        System.out.println("O maior é: " + maior);
        System.out.println("O menor é: " + menor);
    }
}
