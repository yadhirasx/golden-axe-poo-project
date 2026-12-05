package jogo;

public class TyrisFlare extends Guerreiro {
    public TyrisFlare() {
        super("Tyris-Flare", Elemento.FOGO,
                "Guerreira amazona que usa magia de fogo.");
    }

    @Override
    protected void anunciarMagia(Reino reino) {
        if (calcularBonus(reino) == 2)
            System.out.println("   🔥 Tyris-Flare incendeia tudo! As chamas dominam o Reino do Fogo (+2)");
        else
            System.out.println("   🔥 Tyris-Flare lança chamas fora do seu território (+1)");
    }
}