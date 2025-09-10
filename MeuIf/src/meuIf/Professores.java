package meuIf;

public class Professores extends Pessoa {
    private String disciplina;

    public Professores(String nome, int idade, String telefone, String gmail, int cpf, String disciplina) {
        super(nome, idade, telefone, gmail, cpf);
        this.disciplina = disciplina;
    }

    public String getDisciplina() { return disciplina; }
    public void setDisciplina(String disciplina) { this.disciplina = disciplina; }

    @Override
    public String toString() {
        return super.toString() + " | Disciplina: " + disciplina;
    }
}
