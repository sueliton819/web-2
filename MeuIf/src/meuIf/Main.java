package meuIf;

public class Main {
    public static void main(String[] args) {
        // Professores
        Professores professor1 = new Professores("João", 40, "99999-9999", "joao@mail.com", 111, "Matemática");

        // Estudantes
        Estudante estudante1 = new Estudante("Ana", 20, "97777-7777", "ana@mail.com", 222, 123);

        // Técnicos administrativos
        TecnicosAdministrativos tecnico1 = new TecnicosAdministrativos("Carlos", 30, "95555-5555", "carlos@mail.com", 333, "Secretaria");

        // Funcionários do instituto
        FuncionariosDoInstituto funcionario1 = new FuncionariosDoInstituto("Paula", 38, "94444-4444", "paula@mail.com", 444, "Biblioteca");
        // Projetos de pesquisa e extensão
        ProjetoDePesquisaEExtensao projeto1 = new ProjetoDePesquisaEExtensao("Projeto Saúde", "Extensão");
        ProjetoDePesquisaEExtensao projeto2 = new ProjetoDePesquisaEExtensao("Robótica", "Pesquisa");

        Metodos metodo1 = new Metodos();
        metodo1.adicionarProfessores(professor1);
        metodo1.adicionarEstudante(estudante1);
        metodo1.adicionarTecnico(tecnico1);
        metodo1.adicionarFuncionario(funcionario1);
        metodo1.adicionarProjetos(projeto1);
        metodo1.adicionarProjetos(projeto2);

 
        Diario diario1 = new Diario(professor1);
        diario1.adicionarEstudante(estudante1);
        diario1.registrarAula(new Aula("Álgebra", "09/09/2025"));
        metodo1.adicionarDiario(diario1);

        // Mostrar dados
        System.out.println("Diário cadastrado:");
        System.out.println(diario1);
        diario1.mostrarAulas();

       metodo1.exibirItens();
    }
}
