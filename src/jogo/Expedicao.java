package jogo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class Expedicao {
    private final Guerreiro guerreiro;
    private final Random random;
    private final List<Reino> reinos = Reino.criarTodos();
    private final List<Reliquia> reliquias = new ArrayList<>();

    public Expedicao(Guerreiro guerreiro, Random random) {
        this.guerreiro = guerreiro;
        this.random = random;
        Collections.shuffle(reinos, random);       // embaralha UMA vez por partida
    }

    // Tabela de energia: vitória 2, empate 3, derrota por diferença 5
    private int custo(int forcaGuerreiro, int forcaMestre) {
        if (forcaGuerreiro > forcaMestre)  return 2;
        if (forcaGuerreiro == forcaMestre) return 3;
        return 5;
    }

    public void executar() {
        Console.cabecalhoExpedicao(guerreiro, reinos);

        for (Reino reino : reinos) {
            int forcaG = guerreiro.atacar(random);
            int forcaM = reino.getMestre().atacar(random);
            Console.inicioDuelo(guerreiro, reino, forcaG, forcaM);

            int custo = custo(forcaG, forcaM);

            // Regra 2: vai morrer e ainda tem magia -> usa automaticamente
            if (guerreiro.getEnergia() - custo <= 0 && guerreiro.temMagia()) {
                forcaG += guerreiro.usarMagia(reino);   // bônus só deste confronto
                custo = custo(forcaG, forcaM);          // recalcula com o bônus
            }

            guerreiro.receberDano(custo);               // mínimo zero
            boolean venceu = forcaG > forcaM;           // empate = derrota
            boolean conquistou = venceu && guerreiro.estaVivo();
            if (conquistou) reliquias.add(reino.getReliquia());

            Console.fimDuelo(guerreiro, reino, forcaG, forcaM, custo, conquistou);

            if (!guerreiro.estaVivo()) break;           // morreu: expedição termina
        }

        Console.resumoExpedicao(this);
    }

    public int getPontuacao() {
        int total = 0;
        for (Reliquia r : reliquias) total += r.valor();
        return total;
    }

    public String getResultado() {
        if (!guerreiro.estaVivo())  return "derrota por morte do guerreiro";
        if (reliquias.size() >= 2)  return "Vitória";
        return "derrota por relíquias insuficientes";
    }

    public Guerreiro getGuerreiro()      { return guerreiro; }
    public List<Reliquia> getReliquias() { return Collections.unmodifiableList(reliquias); }
}