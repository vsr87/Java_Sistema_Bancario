public interface  RepositorioConta {
    void inserir(Conta Abstrata conta);
    ContaAbstrata procurar(String numero);
    void remover(String numero);
    void atualizar(ContaAbstrata conta);
    boolean existe(String numero);
}
