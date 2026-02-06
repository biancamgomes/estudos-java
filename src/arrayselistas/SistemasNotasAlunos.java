package arrayselistas;
import java.util.Scanner; import java.util.List; import java.util.ArrayList;

public class SistemasNotasAlunos {
    public static void main(String[] args) {
        Scanner scanner;
        scanner = new Scanner(System.in);

        List<String> listaNomesAlunos = new ArrayList<>();
        List<Integer> listaNotasAlunos = new ArrayList<>();

        String reprovado = "Reprovado";
        String aprovado = "Aprovado";

        System.out.println("São quantos alunos? ");
        int quantidadeAlunos = scanner.nextInt();

        scanner.nextLine();

        for (int i = 0; i < quantidadeAlunos; i++){
            System.out.println("Digite o nome do aluno " + (i +1) + ": ");
            String nomeAluno = scanner.nextLine();
            listaNomesAlunos.add(nomeAluno);

            System.out.println("Digite a nota do aluno " + (i + 1) + ": ");
            int notaAluno = scanner.nextInt();
            listaNotasAlunos.add(notaAluno);

            scanner.nextLine();
        }
        for (int i = 0; i < quantidadeAlunos; i++){
            int variavelNotaAluno = listaNotasAlunos.get(i);
            String variavelNomeAluno = listaNomesAlunos.get(i);

            if(variavelNotaAluno < 7){
                System.out.println("Aluno: " + variavelNomeAluno + " | Nota: " + variavelNotaAluno + " | Status: " + reprovado);
            } else {
                System.out.println("Aluno: " + variavelNomeAluno + " | Nota: " + variavelNotaAluno + " | Status: " + aprovado);

            }
        }

    }
}
