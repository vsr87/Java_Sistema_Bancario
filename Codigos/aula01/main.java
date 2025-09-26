public class main {
    public static void main (String[] args) {
        Conta minhaConta = new Conta("12345", 1000.00);
        minhaConta.creditar (200.00);    
        System.out.println("Número da conta: " + minhaConta.getNumero());
        System.out.println("Saldo: R$" + minhaConta.getsaldo());
    }
}