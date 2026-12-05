package jogo;

import java.util.Random;

public class Mestre {
    private final String nome;

    public Mestre(String nome) { this.nome = nome; }

    public int atacar(Random random) { return random.nextInt(6) + 1; }

    public String getNome() { return nome; }
}
