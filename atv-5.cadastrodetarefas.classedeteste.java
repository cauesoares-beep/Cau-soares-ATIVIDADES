public class SistemaTarefasImplTest {

    public static void main(String[] args) throws Exception {

        SistemaTarefasImpl sistema = new SistemaTarefasImpl();

        System.out.println(sistema.cadastraTarefa("Estudar Java"));

        sistema.salvarDados();

        SistemaTarefasImpl outro = new SistemaTarefasImpl();
        outro.recuperarDados();

        System.out.println(
                outro.pesquisaTarefa("Estudar Java")
        );
    }
}
