class Poupanca extends Conta {

    public Poupanca (String num) {
      super(num);
    }
    
    public void renderJuros (double juros) {
      double valor = this.getSaldo() * juros;
      this.creditar(valor);
    }
}