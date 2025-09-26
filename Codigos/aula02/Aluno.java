public class Aluno {
    private String nome;
    private String cpf;
    private int idade;
    private Curso curso;

    public Aluno (String nome, String cpf, int idade, Curso curso) {
        this.cpf = cpf;
        this.nome = nome;
        this.idade = idade;
        this.curso = curso;
    }

    public Aluno (String cpf) {
        this("", cpf, 0, null);
    }

    public String getNome() {
        return this.nome;
    }

    public String getCPF() {
        return this.cpf;
    }

    public int getIdade() {
        return this.idade;
    }

    public Curso getCurso() {
        return this.curso;
    }

    public Curso setCurso(Curso curso) {
        return this.curso = curso;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setCPF(String cpf) {
        this.cpf = cpf;
    }

    public int setIdade(int idade) {
        return this.idade = idade;
    }

}