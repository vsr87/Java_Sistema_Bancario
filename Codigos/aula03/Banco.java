public class Banco {
    private Conta[] contas;
    private int indice;
    private final double taxa = 0.01;
    
    public Banco () {
        this.contas = new Conta[100];
        this.indice = 0;
    }

    public void cadastrarConta(Conta c) {
        contas[indice] = c;
        indice = indice + 1;
    }
    
    //public void creditarConta(String numero, double valor) {}
    // ...

    public Conta acharConta (String numero) {
        int i = 0;
        boolean achado = false;

        while (achado == false && i < this.indice) {
            if(contas[i].getNumero().equals(numero)) {
                return contas[i];
            }
            else {
                i = i + 1;
            }
        }
        if (achado == false) {
            throw new RuntimeException("Nao achou");
        }
        return contas[i];
    }

    public void creditarConta (String numero, double num) {
        Conta c;
        c = this.acharConta(numero);
        c.creditar(num);
    }

    public void debitarConta (String numero, double num) {
        Conta c;
        c = this.acharConta(numero);
        c.debitar(num);
    }

    public void transferir (String conta1, String conta2, double num) {
        Conta c1,c2;
        c1 = this.acharConta(conta1);
        c2 = this.acharConta(conta2);
        c1.debitar(num);
        c2.creditar(num);
    }

    public void renderJuros (String num) {
        Conta c;
        c = this.acharConta(num);
        if (c instanceof PoupancaD) {
            ((PoupancaD) c).renderJuros(taxa);
        }
    }
}