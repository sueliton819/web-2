package meuIf;

public abstract class Pessoa {
    private String nome;
    private int idade;
    private String telefone;
    private String gmail;
    private int cpf;

    public Pessoa(String nome, int idade, String telefone, String gmail, int cpf) {
        this.nome = nome;
        this.idade = idade;
        this.telefone = telefone;
        this.gmail = gmail;
        this.cpf = cpf;
    }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    @Override
    public String toString() {
        return "Nome: " + nome + " | Idade: " + idade + " | Telefone: " + telefone + " | Gmail: " + gmail + " | CPF: " + cpf;
    }
}
