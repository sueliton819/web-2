package meuIf;

public class ProjetoDePesquisaEExtensao {
    private String nome;
    private String tipo;

    public ProjetoDePesquisaEExtensao(String nome, String tipo) {
        this.nome = nome;
        this.tipo = tipo;
    }

    @Override
    public String toString() {
        return "Projeto: " + nome + " | Tipo: " + tipo;
    }
}
