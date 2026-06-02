import java.io.*;
import java.util.HashMap;
import java.util.Map;

public class GravadorDeDados {

    private static final String ARQUIVO = "tarefas.dat";

    public void salvar(Map<String, Tarefa> tarefas) throws IOException {

        ObjectOutputStream out =
                new ObjectOutputStream(new FileOutputStream(ARQUIVO));

        out.writeObject(tarefas);
        out.close();
    }

    public Map<String, Tarefa> recuperar() throws IOException {

        try {
            ObjectInputStream in =
                    new ObjectInputStream(new FileInputStream(ARQUIVO));

            Map<String, Tarefa> tarefas =
                    (Map<String, Tarefa>) in.readObject();

            in.close();
            return tarefas;

        } catch (ClassNotFoundException e) {
            return new HashMap<>();
        }
    }
}
