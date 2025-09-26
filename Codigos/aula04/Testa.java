public class Testa {
    public static void main(String[] args) {
        ContaEspecial contae;
        contae = new ContaEspecial("21.342-7");
        contae.creditar(200.00);
        contae.debitar(100.00);
        contae.renderBonus();
        System.out.print(contae.getSaldo());

        System.out.println();
        
        Conta conta;
        conta = new ContaEspecial("21.342-7");
        conta.creditar(200.00);
        conta.debitar(100.00);
        if (conta instanceof ContaEspecial) {
            ((ContaEspecial) conta).renderBonus();
        }
        System.out.print(conta.getSaldo());
    }
}
