package arrayselistas;
import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;

// Cadastro simples (nome + idade)

public class CadastroSimples {
    public static void main(String[] args) throws InterruptedException {
        Scanner scanner;
        scanner = new Scanner(System.in);

        List<String> listaNomes = new ArrayList<>();
        List<Integer> listaIdades = new ArrayList<>();

        boolean sair = false;

        while (!sair) {
            System.out.println("Você gostaria de: \n 1. Cadastrar uma pessoa \n 2. Mostrar lista \n 3. Sair");
            int escolhaUsuario = scanner.nextInt();

            scanner.nextLine();

            Thread.sleep(1000);

            if (escolhaUsuario == 1) {
                System.out.println("Digite o nome da pessoa a ser cadastrada: ");
                String nome = scanner.nextLine();


                System.out.println("Agora digite a idade: ");
                int idade = scanner.nextInt();

                scanner.nextLine();
                Thread.sleep(1000);

                if (idade <= 0 || idade > 200) {
                    System.out.println("Erro: Idade inválida!");
                    Thread.sleep(1000);
                } else {
                    listaNomes.add(nome);
                    listaIdades.add(idade);
                    System.out.println("Cadastro realizado com sucesso! ");
                    Thread.sleep(1000);
                }

            } else if (escolhaUsuario == 2){
                if (listaNomes.isEmpty()){
                    System.out.println("A lista está vazia! Por favor, cadastre uma pessoa.");
                    Thread.sleep(1000);
                } else {
                for(int i = 0; i < listaNomes.size(); i++){
                    String variavelListaNomes = listaNomes.get(i);
                    int varivavelListaIdades = listaIdades.get(i);

                    System.out.println("Nome: " + variavelListaNomes + " | Idade: " + varivavelListaIdades);
                }
            }

            } else if (escolhaUsuario == 3){
                System.out.println("Obrigado por utlizar nosso sistema!");
                sair = true;
            } else {
                System.out.println("Opção Inválida!");
            }
        }
    }
}
