package app;

import java.sql.Connection;
import java.sql.Statement;
import java.sql.PreparedStatement;

public class AlunoDAO {
	public static void createTable() {
        String sql = "CREATE TABLE IF NOT EXISTS alunos ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT,"
                + "nome TEXT,"
                + "idade INTEGER,"
                + "turma TEXT,"
                + "email TEXT)";

        try (Connection conn = DB.connect();
             Statement stmt = conn.createStatement()) {

            stmt.execute(sql);
            System.out.println("Tabela criada!");

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public static void insert(String nome, int idade, String turma, String email) {

        String sql = "INSERT INTO alunos(nome,idade,turma,email) VALUES(?,?,?,?)";

        try (Connection conn = DB.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, nome);
            ps.setInt(2, idade);
            ps.setString(3, turma);
            ps.setString(4, email);

            ps.executeUpdate();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
    
    public static java.util.List<String[]> getAll() {

        java.util.List<String[]> lista = new java.util.ArrayList<>();

        String sql = "SELECT * FROM alunos";

        try (java.sql.Connection conn = DB.connect();
             java.sql.Statement stmt = conn.createStatement();
             java.sql.ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                String[] row = {
                    String.valueOf(rs.getInt("id")),
                    rs.getString("nome"),
                    String.valueOf(rs.getInt("idade")),
                    rs.getString("turma"),
                    rs.getString("email")
                };
                lista.add(row);
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        return lista;
    }
}
