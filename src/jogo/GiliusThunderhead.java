package jogo;

public class GiliusThunderhead extends Guerreiro {
    public GiliusThunderhead() {
        super("Gilius-Thunderhead", Elemento.TROVAO,
                "Guerreiro anão que usa magia de relâmpago.");
    }

    @Override
    protected void anunciarMagia(Reino reino) {
        if (calcularBonus(reino) == 2)
            System.out.println("   ⚡ Gilius chama a tempestade! Os raios obedecem no Reino do Trovão (+2)");
        else
            System.out.println("   ⚡ Gilius faz relâmpagos cortarem o céu (+1)");
    }
}