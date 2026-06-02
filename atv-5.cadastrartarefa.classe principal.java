import java.io.IOException;
import java.util.*;

public class SistemaTarefasImpl implements SistemaTarefas {

    private Map<String, Tarefa> tarefas;
    private GravadorDeDados gravador;

    public SistemaTarefasImpl() {
        tarefas = new HashMap<>();
        gravador = new GravadorDeDados();
    }

    @Override
    public boolean cadastraTarefa(String nome) {
        if (tarefas.containsKey(nome)) {
            return false;
        }
        tarefas.put(nome, new Tarefa(nome));
        return true;
    }

    @Override
    public Collection<Tarefa> pesquisaTarefa(String nome) {
        List<Tarefa> resultado = new ArrayList<>();

        if (tarefas.containsKey(nome)) {
            resultado.add(tarefas.get(nome));
        }

        return resultado;
    }

    @Override
    public boolean removeTarefa(String nome) {
        return tarefas.remove(nome) != null;
    }

    @Override
    public void salvarDados() throws IOException {
        gravador.salvar(tarefas);
    }

    @Override
    public void recuperarDados() throws IOException {
        tarefas = gravador.recuperar();
    }
}
