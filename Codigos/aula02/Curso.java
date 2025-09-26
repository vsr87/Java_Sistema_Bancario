public class Curso {
    private int codigo;
    private String nome;

    public Curso (int codigo, String nome) {
        this.codigo = codigo;
        this.nome = nome;
    }

    public String getNome() {
        return this.nome;
    }

    public int getCodigo() {
        return this.codigo;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int setCodigo(int codigo) {
        return this.codigo = codigo;
    }
}