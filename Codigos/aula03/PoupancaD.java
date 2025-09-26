public class PoupancaD extends Conta {
    public PoupancaD (String numero) {
        super(numero);
    }

    public void renderJuros(double taxa) {
        this.creditar(this.getsaldo() * taxa);
    }
}