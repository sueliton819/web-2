package meuIf;

public class TecnicosAdministrativos extends Pessoa {
    private String cargo;

    public TecnicosAdministrativos(String nome, int idade, String telefone, String gmail, int cpf, String cargo) {
        super(nome, idade, telefone, gmail, cpf);
        this.cargo = cargo;
    }

    @Override
    public String toString() {
        return super.toString() + " | Cargo: " + cargo;
    }
}
