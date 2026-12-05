package jogo;

public class AxBattler extends Guerreiro {
    public AxBattler() {
        super("Ax-Battler", Elemento.TERRA,
                "Guerreiro bárbaro que usa magia vulcânica.");
    }

    @Override
    protected void anunciarMagia(Reino reino) {
        if (calcularBonus(reino) == 2)
            System.out.println("   🌋 Ax-Battler faz o chão tremer! A fúria vulcânica ruge em casa (+2)");
        else
            System.out.println("   🌋 Ax-Battler invoca a fúria vulcânica em terra estranha (+1)");
    }
}