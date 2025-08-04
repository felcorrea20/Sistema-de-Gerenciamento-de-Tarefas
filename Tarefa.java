public class Tarefa {
    String titulo;
    String descricao;
    String status;

    public Tarefa(String titulo, String descricao) {
        this.titulo = titulo;
        this.descricao = descricao;
        this.status = "Pendente";
    }

    @Override
    public String toString() {
        return "Título: " + titulo + " | Descrição: " + descricao + " | Status: " + status;
    }
}
