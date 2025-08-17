import java.sql.*;
public class LivroDAO extends BaseDAO {
    Livro livro = new Livro();
    public void obterTodos() throws SQLException {
        String sql = "SELECT id_livro, titulo FROM livro";
        try (Connection con = con(); PreparedStatement pre = con.prepareStatement(sql); ResultSet rs = pre.executeQuery()) {
            while (rs.next()) {
                int id = rs.getInt("id_livro");
                String titulo = rs.getString("titulo");

                Livro livro = new Livro(); // Cria novo objeto para cada registro
                livro.setIdLivro(id);
                livro.setTitulo(titulo);

                // Aqui você pode adicionar o livro a uma lista, imprimir, etc.
                System.out.println("ID: " + livro.getIdLivro() + ", Título: " + livro.getTitulo());
            }
        } catch (SQLException e) {
            System.out.println("Não encontramos");
            e.printStackTrace(); // Ajuda a entender o erro
        }
    }

}
