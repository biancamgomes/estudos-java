package lacosderepeticao;
import java.util.Scanner; import java.util.List; import java.util.ArrayList;

public class SistemaEstoque {
    public static void main(String[] args) throws InterruptedException{
        Scanner scanner;
        scanner = new Scanner(System.in);

        List<String> listaProdutos = new ArrayList<>();
        listaProdutos.add("Arroz");
        listaProdutos.add("Feijão");
        listaProdutos.add("Macarrão");

        boolean sair = false;

        while (!sair){
            System.out.println("Escolha uma opção: \n 1. Ver Itens \n 2. Adicionar Item \n 3. Remover Item \n 4. Sair");
            int opcaoUsuario = scanner.nextInt();

            scanner.nextLine();

            switch (opcaoUsuario) {
                case 1:
                    System.out.println(listaProdutos);
                    break;
                case 2:
                    Thread.sleep(1000);
                    System.out.println("Ok.");
                    Thread.sleep(1000);
                    System.out.println("Qual produto gostaria de acrescentar? ");
                    String produtoAcrescentar = scanner.nextLine();
                    listaProdutos.add(produtoAcrescentar);
                    System.out.println("Pronto! O produto " + produtoAcrescentar + " acrestentado no estoque! ");
                    break;

                case 3:
                    System.out.println("Certo... Você quer remover um produto.");
                    Thread.sleep(1000);
                    System.out.println("Digite o produto deseja remover: ");
                    String produtoRemover = scanner.nextLine();

                    if(!listaProdutos.remove(produtoRemover)){
                        System.out.println("Produto não encontrado na lista");
                    } else {
                        listaProdutos.remove(produtoRemover);
                        System.out.println("Pronto! O produto " + produtoRemover + " removido no estoque! ");
                    }
                    break;
                case 4:
                    System.out.println("Obrigado por usar o Sistema Estoquex!");
                    Thread.sleep(1000);
                    System.out.println("Até breve! ");
                    sair = true;
                    break;
            }
        }
    }
}
