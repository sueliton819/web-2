package meuIf;

import java.util.ArrayList;

public class Diario {
    private Professores professor;
    private ArrayList<Estudante> estudantes;
    private ArrayList<Aula> aulas;

    public Diario(Professores professor) {
        this.professor = professor;
        this.estudantes = new ArrayList<>();
        this.aulas = new ArrayList<>();
    }

    public void adicionarEstudante(Estudante e) { estudantes.add(e); }
    public void registrarAula(Aula a) { aulas.add(a); }

    @Override
    public String toString() {
        return "Professor: " + professor.getNome() + " | Estudantes: " + estudantes.size() + " | Aulas: " + aulas.size();
    }

    public void mostrarAulas() {
        for (Aula a : aulas) System.out.println(a);
    }
}
