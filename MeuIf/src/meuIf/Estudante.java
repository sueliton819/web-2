package meuIf;

public class Estudante extends Pessoa {
	private int matricula;
	private String disciplinas;

	// Constructor
	public Estudante(String nome, int idade, String telefone, String gmail, int cpf, int matricula) {
		super(nome, idade, telefone, gmail, cpf);
		this.matricula = matricula;
		this.disciplinas = disciplinas;
	}

	// Gets e sets
	public int getMatricula() {
		return matricula;
	}

	public void setMatricula(int matricula) {
		this.matricula = matricula;
	}

	public String getDisciplinas() {
		return disciplinas;
	}

	public void setDisciplinas(String disciplinas) {
		this.disciplinas = disciplinas;
	}
	
	// Metodos
	public String toString() {
		return super.toString() + "\nMatricula: " + matricula + "\nDisciplinas: " + disciplinas;
	}

}
