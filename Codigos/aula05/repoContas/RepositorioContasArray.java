public class RepositorioContasArray implements RepositorioConta {
    private ContaAbstrata[] contas;
    private int indice;

    public RepositorioContasArray() {
        contas = new ContaAbstrata[100];
        indice = 0;
    }
}