package meuIf;

public class FuncionariosDoInstituto extends Pessoa {
    private String cargo;

    public FuncionariosDoInstituto(String nome, int idade, String telefone, String gmail, int cpf, String cargo) {
        super(nome, idade, telefone, gmail, cpf);
        this.cargo = cargo;
    }

    @Override
    public String toString() {
        return super.toString() + " | Cargo: " + cargo;
    }
}
