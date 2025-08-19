import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UsuarioDAO extends BaseDAO {
    public void obterTodos() {
        String sql = "SELECT id_usuario, nome FROM usuario";
        try (
                Connection con = con(); PreparedStatement pre = con.prepareStatement(sql); ResultSet rs = pre.executeQuery()) {
                while (rs.next()) {
                int id = rs.getInt("id_usuario");
                String titulo = rs.getString("nome");

                Usuario usuario = new Usuario(); // Cria novo objeto para cada registro
                usuario.setId(id);
                usuario.setNome(titulo);

                System.out.println("ID: " + usuario.getId() + ", Nome: " + usuario.getNome());
            }
        }catch (SQLException e){
            e.printStackTrace();
            System.out.println("Não encontramos dados");
        }
    }
}