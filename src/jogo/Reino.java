package jogo;

import java.util.ArrayList;
import java.util.List;

public class Reino {
    private final String nome;
    private final Elemento elemento;
    private final Mestre mestre;
    private final Reliquia reliquia;

    public Reino(String nome, Elemento elemento, Mestre mestre, Reliquia reliquia) {
        this.nome = nome;
        this.elemento = elemento;
        this.mestre = mestre;
        this.reliquia = reliquia;
    }

    // Os três reinos são definidos no código (uma lista nova a cada partida)
    public static List<Reino> criarTodos() {
        List<Reino> reinos = new ArrayList<>();
        reinos.add(new Reino("Reino da Terra", Elemento.TERRA, new Mestre("Mestre da Terra"),
                new Reliquia("Coração de Pedra",
                        "Uma pedra escura esculpida em forma de coração, guardada no interior da fortaleza do Reino da Terra.", 10)));
        reinos.add(new Reino("Reino do Fogo", Elemento.FOGO, new Mestre("Mestra do Fogo"),
                new Reliquia("Rubi da Chama",
                        "Uma gema vermelha cujo brilho lembra uma brasa, protegida pela Mestra do Fogo.", 20)));
        reinos.add(new Reino("Reino do Trovão", Elemento.TROVAO, new Mestre("Mestre do Trovão"),
                new Reliquia("Cristal da Tempestade",
                        "Um cristal translúcido atravessado por veios que lembram relâmpagos, guardado no Reino do Trovão.", 30)));
        return reinos;
    }

    public String getNome()        { return nome; }
    public Elemento getElemento()  { return elemento; }
    public Mestre getMestre()      { return mestre; }
    public Reliquia getReliquia()  { return reliquia; }
}