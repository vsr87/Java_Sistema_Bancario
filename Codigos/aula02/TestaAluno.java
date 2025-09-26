public class TestaAluno {
    public static void main(String[] args) {
        Curso c = new Curso(1, "EC");
        Aluno a = new Aluno("Vini", "123", 20, c);
        System.out.println("Nome do aluno: " + a.getNome());
        System.out.println("CPF do aluno: " + a.getCPF());
        System.out.println("Idade do aluno: " + a.getIdade());
        System.out.println("Nome do curso do aluno: " + a.getCurso().getNome());
        System.out.println("Codigo do curso do aluno: " + a.getCurso().getCodigo());

        System.out.println("\nMudanças:");
        a.setCPF("456");
        System.out.println("Novo CPF do aluno: " + a.getCPF());
        a.setNome("Vinicius");
        System.out.println("Novo Nome do aluno: " + a.getNome());
        a.setIdade(21);
        System.out.println("Nova Idade do aluno: " + a.getIdade());
        c.setCodigo(2);
        c.setNome("CC");
        System.out.println("Novo Nome do curso do aluno: " + a.getCurso().getNome());
        System.out.println("Novo Codigo do curso do aluno: " + a.getCurso().getCodigo());
    }
}