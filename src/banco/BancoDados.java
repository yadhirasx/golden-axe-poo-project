package banco;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BancoDados {
    private static final String URL = "jdbc:sqlite:golden_axe.db";

    private static Connection abrir() throws SQLException {
        return DriverManager.getConnection(URL);
    }

    // Cria a tabela e zera os dados, para os ids saírem 1, 2, 3
    public static void inicializar() throws SQLException {
        try (Connection c = abrir(); Statement s = c.createStatement()) {
            s.execute("CREATE TABLE IF NOT EXISTS expedicao ("
                    + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                    + "guerreiro TEXT NOT NULL, "
                    + "pontuacao INTEGER NOT NULL, "
                    + "resultado TEXT NOT NULL)");
            s.execute("DELETE FROM expedicao");
            s.execute("DELETE FROM sqlite_sequence WHERE name='expedicao'");
        }
    }

    public static void salvar(String guerreiro, int pontuacao, String resultado) throws SQLException {
        String sql = "INSERT INTO expedicao (guerreiro, pontuacao, resultado) VALUES (?, ?, ?)";
        try (Connection c = abrir(); PreparedStatement p = c.prepareStatement(sql)) {
            p.setString(1, guerreiro);
            p.setInt(2, pontuacao);
            p.setString(3, resultado);
            p.executeUpdate();
        }
    }

    public static List<RegistroExpedicao> listarTodos() throws SQLException {
        return consultar("SELECT * FROM expedicao ORDER BY id");
    }

    public static List<RegistroExpedicao> listarRank() throws SQLException {
        return consultar("SELECT * FROM expedicao ORDER BY pontuacao DESC, id ASC");
    }

    private static List<RegistroExpedicao> consultar(String sql) throws SQLException {
        List<RegistroExpedicao> lista = new ArrayList<>();
        try (Connection c = abrir(); Statement s = c.createStatement();
             ResultSet rs = s.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(new RegistroExpedicao(rs.getInt("id"), rs.getString("guerreiro"),
                        rs.getInt("pontuacao"), rs.getString("resultado")));
            }
        }
        return lista;
    }
}