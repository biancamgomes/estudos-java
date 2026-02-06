package arrayselistas;

import java.util.List; import java.util.ArrayList; import java.util.Scanner; import java.util.Collections;

// Objetivo: Identificar os extremos do conjunto.

public class MaiorEMenor {
    public static void main(String[] args) throws InterruptedException {
        Scanner scanner;
        scanner = new Scanner(System.in);

        List<Double> listaDeNumeros = new ArrayList<>();

        System.out.println("Bem vinde! Vamos começar?");
        Thread.sleep(1000);
        System.out.println("Para SIM digite 1, para NÃO digite 2");
        int escolhaIncial = scanner.nextInt();

        scanner.nextLine();

        if(escolhaIncial == 1){
            System.out.println("Perfeito! Então vamos começar. ");
            Thread.sleep(1000);
            System.out.println("Quantos números gostaria de colocar nesse conjunto? ");
            int quantidadeNumeros = scanner.nextInt();

            System.out.println("Ok, então você quer adicionar " + quantidadeNumeros + " número (s) na lista.");
            Thread.sleep(1000);
            System.out.println("Um momento...");
            Thread.sleep(1000);

            scanner.nextLine();

            for (int i = 0; i < quantidadeNumeros; i++){
                System.out.println("Digite o número " + (i + 1) + ":");
                double numeroConjunto = scanner.nextDouble();
                listaDeNumeros.add(numeroConjunto);
            }
            double maior = Collections.max(listaDeNumeros);
            double menor = Collections.min(listaDeNumeros);

            System.out.println("O maior número é: " + maior);
            System.out.println("O menor número é: " + menor);
        } else {
            System.out.println("Não quer continuar? Tudo bem... :(");
            Thread.sleep(1000);
            System.out.println("Até a próxima! ");
        }

    }
}
