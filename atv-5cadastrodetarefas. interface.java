import java.io.IOException;
import java.util.Collection;

/**
 * Sistema de gerenciamento de tarefas.
 */
public interface SistemaTarefas {

    boolean cadastraTarefa(String nome);

    Collection<Tarefa> pesquisaTarefa(String nome);

    boolean removeTarefa(String nome);

    void salvarDados() throws IOException;

    void recuperarDados() throws IOException;
}
