public class ContaComGerador {
    private int numero;
    private double saldo;
    private static int proximo = 0; // variavel compartilhada enttre as contas

    public ContaComGerador() {
        this.numero = ContaComGerador.getProximo();
        this.saldo = 0.0;
    }
    private static int getProximo() {
        proximo = proximo + 1;
        // this.saldo = 0.0  --> isso gera erro de compilaçao, pois saldo não é atributo static
        return proximo;
    }
}
