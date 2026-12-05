package jogo;

import banco.RegistroExpedicao;
import java.util.List;

public class Console {

    public static void banner() {
        System.out.println("==============================================");
        System.out.println("   GOLDEN AXE: A EXPEDIÇÃO DOS TRÊS REINOS");
        System.out.println("==============================================");
    }

    public static void mensagem(String texto) {
        System.out.println(texto);
    }

    public static void cabecalhoExpedicao(Guerreiro g, List<Reino> reinos) {
        System.out.println();
        System.out.println("----------------------------------------------");
        System.out.println("Guerreiro: " + g.getNome() + " | Magia: " + g.getElemento().getNome());
        System.out.println(g.getDescricao());
        System.out.println("Energia inicial: " + g.getEnergia() + " | Magia disponível: 1");
        System.out.print("Ordem dos reinos: ");
        for (int i = 0; i < reinos.size(); i++) {
            System.out.print(reinos.get(i).getNome() + (i < reinos.size() - 1 ? " -> " : ""));
        }
        System.out.println();
        System.out.println("----------------------------------------------");
    }

    public static void inicioDuelo(Guerreiro g, Reino reino, int forcaG, int forcaM) {
        System.out.println();
        System.out.println("▶ " + reino.getNome() + " | " + reino.getMestre().getNome());
        System.out.println("   Ataque " + g.getNome() + ": " + forcaG
                + " | Ataque " + reino.getMestre().getNome() + ": " + forcaM);
    }

    public static void fimDuelo(Guerreiro g, Reino reino, int forcaFinal, int forcaM,
                                int custo, boolean conquistou) {
        String resultado;
        if (forcaFinal > forcaM)       resultado = "Vitória";
        else if (forcaFinal == forcaM) resultado = "Derrota por empate";
        else                           resultado = "Derrota por diferença de força";

        System.out.println("   Força final: " + forcaFinal + " x " + forcaM + " -> " + resultado
                + " (-" + custo + " de energia)");
        System.out.println("   Energia restante: " + g.getEnergia());

        if (conquistou)           System.out.println("   ✔ Relíquia conquistada: " + reino.getReliquia().nome());
        else if (!g.estaVivo())   System.out.println("   ✖ " + g.getNome() + " morreu! A expedição termina aqui.");
        else                      System.out.println("   ✖ Segue viagem sem a relíquia.");
    }

    public static void resumoExpedicao(Expedicao e) {
        System.out.println();
        System.out.println("=== RESUMO: " + e.getGuerreiro().getNome() + " ===");
        if (e.getReliquias().isEmpty()) {
            System.out.println("Nenhuma relíquia conquistada.");
        } else {
            for (Reliquia r : e.getReliquias()) {
                System.out.println("• " + r.nome() + " (" + r.valor() + " pontos)");
                System.out.println("  " + r.descricao());
            }
        }
        System.out.println("Pontuação total: " + e.getPontuacao());
        System.out.println("Energia final: " + e.getGuerreiro().getEnergia());
        System.out.println("Resultado: " + e.getResultado());
    }

    public static void tabela(String titulo, List<RegistroExpedicao> registros) {
        System.out.println();
        System.out.println("=== " + titulo + " ===");
        System.out.printf("%-4s %-20s %-10s %s%n", "id", "Guerreiro", "Pontuação", "Resultado");
        for (RegistroExpedicao r : registros) {
            System.out.printf("%-4d %-20s %-10d %s%n",
                    r.id(), r.guerreiro(), r.pontuacao(), r.resultado());
        }
    }

    public static void rank(List<RegistroExpedicao> registros) {
        System.out.println();
        System.out.println("=== RANK DAS EXPEDIÇÕES ===");
        System.out.printf("%-4s %-20s %-10s %s%n", "Pos", "Guerreiro", "Pontuação", "Resultado");
        int pos = 1;
        for (RegistroExpedicao r : registros) {
            System.out.printf("%-4s %-20s %-10d %s%n",
                    pos++ + "º", r.guerreiro(), r.pontuacao(), r.resultado());
        }
    }
}