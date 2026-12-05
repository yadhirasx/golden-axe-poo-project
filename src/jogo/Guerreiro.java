package jogo;

import java.util.Random;

public abstract class Guerreiro {
    private final String nome, descricao;
    private final Elemento elemento;
    private int energia = 9;
    private boolean magiaDisponivel = true;

    protected Guerreiro(String nome, Elemento elemento, String descricao) {
        this.nome = nome;
        this.elemento = elemento;
        this.descricao = descricao;
    }

    public int atacar(Random random) {
        return random.nextInt(6) + 1;          // força de 1 a 6
    }

    public int calcularBonus(Reino reino) {
        return elemento == reino.getElemento() ? 2 : 1;
    }

    public int usarMagia(Reino reino) {
        magiaDisponivel = false;               // consumida sempre
        anunciarMagia(reino);                  // polimorfismo
        return calcularBonus(reino);
    }

    protected abstract void anunciarMagia(Reino reino);

    public void receberDano(int custo) { energia = Math.max(0, energia - custo); }
    public boolean estaVivo()          { return energia > 0; }
    public boolean temMagia()          { return magiaDisponivel; }
    public int getEnergia()            { return energia; }
    public String getNome()            { return nome; }
    public String getDescricao()       { return descricao; }
    public Elemento getElemento()      { return elemento; }
}