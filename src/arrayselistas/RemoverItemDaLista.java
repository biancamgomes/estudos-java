package arrayselistas;
import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;

// Exercício para trabalhar o "remove" da Lista.

public class RemoverItemDaLista {
    public static void main(String[] args) throws InterruptedException {
        Scanner scanner;
        scanner=new Scanner(System.in);
        List<String> listaDeProdutos = new ArrayList<>();

        boolean sair = false;

        while(!sair){

            // menu
            System.out.println("Digite o que cê quer:" +
                    "\n1. Adicionar um Produto \n2. Ver a lista de Produtos  " +
                    "\n3. Remover um Produto \n4. Sair");

            // verificar se é inteiro e voltar no menu caso NÃO FOR
            if(!scanner.hasNextInt()){
                System.out.println("Digite um número válido! ");
                scanner.nextLine();
                continue;
            }
            int escolhaUsuario = scanner.nextInt();

            scanner.nextLine();

            switch (escolhaUsuario){
                case 1:
                    System.out.println("Qual produto quer adicionar? ");
                    String adicionarProduto = scanner.nextLine().toLowerCase();

                    // Verificar se a pessoa digitou alguma coisa kkkk se digitou, o "produto" vai ser adicionado na lista
                    if(adicionarProduto.isBlank()){
                        System.out.println("Colega... O produto que você quer adicionar não pode ficar vazio!");
                        continue;
                    } else {
                        listaDeProdutos.add(adicionarProduto.toLowerCase());
                        System.out.println("Produto '"+adicionarProduto+"' adicionado!");
                    }
                    Thread.sleep(1000);
                    break;
                case 2:
                    // Verificar se a lista de produtos está vazia, se ela estiver volta no menu, senão a lista é exibida
                    if (listaDeProdutos.isEmpty()){
                        System.out.println("Não tem o que MOSTRAR, a lista está vazia!");
                        continue;
                    } else {
                        System.out.println("Lista de produtos: ");
                        for (int i = 0; i < listaDeProdutos.size(); i++){
                            System.out.println((i+1) + ". " + listaDeProdutos.get(i));
                        }
                    }
                    Thread.sleep(1000);
                    break;
                case 3:
                    if (listaDeProdutos.isEmpty()) {
                        System.out.println("Não tem o que REMOVER, a lista está vazia!");
                        break;
                    }
                    System.out.println("Verifique os produtos atuais do Estoque: ");
                    for (int i = 0; i < listaDeProdutos.size(); i++) {
                        System.out.println((i + 1) + ". " + listaDeProdutos.get(i));

                    }
                    System.out.println("Digite o número do produto que você quer remover: ");

                    if (!scanner.hasNextInt()){
                       System.out.println("Digite um número válido!");
                       scanner.nextLine();
                       Thread.sleep(1000);
                       break;
                    }
                    int produtoRemover = scanner.nextInt();
                    scanner.nextLine();

                    if(produtoRemover < 1 || produtoRemover > listaDeProdutos.size()){
                       System.out.println("Número Inválido! Produto não existe.");
                       Thread.sleep(1000);
                       break;
                    }

                    String produtoRemovido = listaDeProdutos.remove(produtoRemover-1);
                    System.out.println("Produto '"+produtoRemovido+"' removido com sucesso!");
                    Thread.sleep(1000);
                    break;

                case 4:
                    System.out.println("Obrigado por usar nosso sistema!\nAté mais.");
                    sair=true;
            }
        }
    }
}