package jogo;

import banco.BancoDados;
import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.sql.SQLException;
import java.util.List;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        // Força UTF-8 na saída para acentos e emojis aparecerem corretamente
        System.setOut(new PrintStream(new FileOutputStream(FileDescriptor.out), true, StandardCharsets.UTF_8));
        System.setErr(new PrintStream(new FileOutputStream(FileDescriptor.err), true, StandardCharsets.UTF_8));

        Console.banner();
        Random random = new Random();

        try {
            BancoDados.inicializar();

            List<Guerreiro> guerreiros = List.of(
                    new AxBattler(), new TyrisFlare(), new GiliusThunderhead());

            for (Guerreiro g : guerreiros) {
                Expedicao expedicao = new Expedicao(g, random);
                expedicao.executar();
                BancoDados.salvar(g.getNome(), expedicao.getPontuacao(), expedicao.getResultado());
                Console.mensagem("\n💾 Resultado salvo no banco de dados.");
            }

            Console.tabela("RESULTADOS DAS EXPEDIÇÕES", BancoDados.listarTodos());
            Console.rank(BancoDados.listarRank());

        } catch (SQLException e) {
            System.err.println("Erro no banco de dados: " + e.getMessage());
        }
    }
}