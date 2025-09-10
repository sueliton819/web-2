package meuIf;

import java.util.ArrayList;

public class Metodos {
	private ArrayList<Professores> professor;
	private ArrayList<Estudante> estudante;
	private ArrayList<TecnicosAdministrativos> tecnico;
	private ArrayList<FuncionariosDoInstituto> funcionario;
	private ArrayList<ProjetoDePesquisaEExtensao> projeto;
	private ArrayList<Diario> diario;
	
	// Constructor
	public Metodos() {
		this.professor = new ArrayList<>();
		this.estudante = new ArrayList<>();
		this.tecnico = new ArrayList<>();
		this.funcionario = new ArrayList<>();
		this.projeto = new ArrayList<>();
		this.diario = new ArrayList<>();
	}

	// Adicionar professor
	public void adicionarProfessores(Professores professores) {
		professor.add(professores);
	}
	
	// Adicionar estudante
	public void adicionarEstudante(Estudante estudantes) {
		estudante.add(estudantes);
	}
	
	// Adicionar tecnicos
	public void adicionarTecnico(TecnicosAdministrativos tecnicos) {
		tecnico.add(tecnicos);
	}
	
	// Adicionar funcionarios
	public void adicionarFuncionario(FuncionariosDoInstituto funcionarios) {
		funcionario.add(funcionarios);
	}
	
	// Adicionar projetos
	public void adicionarProjetos(ProjetoDePesquisaEExtensao projetos) {
		projeto.add(projetos);
	}
	
	// Adicionar diario
	public void adicionarDiario(Diario diarios) {
		diario.add(diarios);
	}
	
	// exibir itens
	public void exibirItens() {
		System.out.println("\nProjetos cadastrados:");
		for (ProjetoDePesquisaEExtensao p : projeto) {
			System.out.println(p);
			
		}
		
		System.out.println("\nTécnicos cadastrados:");
        for (TecnicosAdministrativos t : tecnico) {
            System.out.println(t);
        }
	}
}
