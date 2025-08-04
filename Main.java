import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        String menu = """
                [1] Adicionar tarefa
                [2] Listar tarefas pendentes
                [3] Concluir tarefa
                [4] Sair
                """;
        int escolha = 0;

        List<Tarefa> tarefas = new ArrayList<>();

        do {
            System.out.print(menu);
            System.out.print("Escolha: ");
            escolha = leitor.nextInt();
            System.out.println();

            switch (escolha) {
                case 1:
                    System.out.print("Título: ");
                    leitor.nextLine();
                    String titulo = leitor.nextLine();

                    System.out.print("Descrição: ");
                    String descricao = leitor.nextLine();

                    tarefas.add(new Tarefa(titulo, descricao));

                    System.out.println("Tarefa adicionada com sucesso!\n");
                    break;

                case 2:
                    System.out.println("Tarefas pendentes: ");
                    boolean temTarefaPendente = false;

                    for (Tarefa t : tarefas) {
                        if (t.status.equalsIgnoreCase("Pendente")) {
                            System.out.println(t);
                            temTarefaPendente = true;
                        }
                    }

                    if (!temTarefaPendente) {
                        System.out.println("Não há tarefas pendentes");
                    }

                    System.out.println();
                    break;

                case 3:
                    System.out.println("Digite o titulo da tarefa: ");
                    leitor.nextLine();
                    String tituloTarefa = leitor.nextLine();

                    boolean existeTitulo = false;

                    for (Tarefa t : tarefas) {
                        if (t.titulo.equalsIgnoreCase(tituloTarefa)) {
                            t.status = "Concluído";
                            existeTitulo = true;

                            System.out.println("Tarefa concluída com sucesso!");
                        }
                    }

                    if (!existeTitulo) {
                        System.out.println("Titulo nao encontrado");
                    }

                    System.out.println();
                    break;

                case 4:
                    System.out.println("Adeus");
                    break;
            }
        } while (escolha != 4);
    }
}
