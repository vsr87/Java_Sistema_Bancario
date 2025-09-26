public class Conta {
    private String numero;
    private double saldo;

    
    public Conta (String numConta) {
        saldo = 0;
        numero = numConta;
    }
    
    /*
    public Conta (String numero, double saldo) {
        this.numero = numero;
        this.saldo = saldo;
    }
    */

    public void creditar (double valor) {
        saldo = saldo + valor;
    }

    public void debitar (double valor) {
        saldo = saldo - valor;
    }

    public double getsaldo() {
        return saldo;
    }

    public String getNumero() {
        return numero;
    }
}

/* Função (métodos) em java:
    public (tipo do retorno) (nome da funcao) (parametro)

    -> void se não tiver retorno
    -> parametro pode ser vazio
 */

 
