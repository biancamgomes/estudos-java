package arrayselistas;
import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;

// Exercício de uma Busca por Nome Simples

public class BuscaPorNome {
    public static void main(String[] args) throws InterruptedException {
        Scanner scanner;
        scanner = new Scanner(System.in);

        List<String> listaNome = new ArrayList<>();

        boolean sair = false;

        while (!sair) {
            System.out.println("Escolha: \n 1. Ver a Lista \n 2. Buscar um Nome \n 3. Adicionar um Nome \n 4. Sair");

            /* Lógica para evitar String ou outros bgl no input de int e quebrar o programa */
            if (!scanner.hasNextInt()) {
                System.out.println("Opção Inválida! Digite um número.");
                scanner.nextLine();
                Thread.sleep(1000);
                continue;
            }
            int escolhaUsuario = scanner.nextInt();
            scanner.nextLine();

            if (escolhaUsuario == 1) {
                /* Lógica lista vazia*/
                if (listaNome.isEmpty()) {
                    System.out.println("A lista no momento está vazia. Por favor, adicione um nome!");
                    Thread.sleep(2000);
                } else {
                    System.out.println("Lista de nomes: ");
                    for (int i = 0; i < listaNome.size(); i++) {
                        System.out.println((i + 1) + ". " + listaNome.get(i));
                    }
                    Thread.sleep(2000);
                }
            } else if (escolhaUsuario == 2) {
                if (listaNome.isEmpty()) {
                    System.out.println("A lista no momento está vazia. Por favor, adicione um nome!");
                    Thread.sleep(2000);
                } else {
                    System.out.println("Qual nome gostaria de buscar? ");
                    String nomeParaBuscar = scanner.nextLine().toLowerCase();

                    if(listaNome.contains(nomeParaBuscar)){
                        System.out.println("O nome '" + nomeParaBuscar + "' está na lista");
                    } else {
                        System.out.println("Nome não Encontrado!");
                    }
                    Thread.sleep(2000);
                }
            }else if (escolhaUsuario == 3) {
                    System.out.println("Digite o nome que você quer adicionar: ");
                    String adicionarNome = scanner.nextLine();

                    if (adicionarNome.isBlank()) {
                        System.out.println("Erro: o nome não pode ser vazio!");
                        Thread.sleep(2000);
                        continue;
                    } else {
                        listaNome.add(adicionarNome.toLowerCase());
                        System.out.println("Nome '" + adicionarNome + "' adicionado com SUCESSO!");
                    }
                Thread.sleep(2000);
            } else if (escolhaUsuario == 4) {
                    System.out.println("Obrigada diva!\nVolte sempre");
                    sair = true;
                } else {
                    System.out.println("Opção Inválida!");
                }
            }
        }
    }

