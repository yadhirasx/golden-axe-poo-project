package jogo;

public enum Elemento {
    TERRA("Terra"), FOGO("Fogo"), TROVAO("Trovão");

    private final String nome;
    Elemento(String nome) { this.nome = nome; }
    public String getNome() { return nome; }
}