package meuIf;

import java.util.ArrayList;

public class Aula {
    private String conteudo;
    private String data;

    public Aula(String conteudo, String data) {
        this.conteudo = conteudo;
        this.data = data;
    }

    @Override
    public String toString() {
        return data + " - " + conteudo;
    }
}
