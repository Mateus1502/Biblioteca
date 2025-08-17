import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;

public class EmprestimoDAO extends BaseDAO {
    LocalDate dataAtual = LocalDate.now();
    Usuario usuario = new Usuario();
    Emprestimo emprestimo = new Emprestimo();
    public void quantidadeDeLivrosComUsuario(int usuario){
        String sql = "SELECT COUNT (*) FROM emprestimo WHERE id_usuario =?";
        try(Connection con = con();PreparedStatement pre = con.prepareStatement(sql);){
            pre.setInt(1, usuario);
            ResultSet rs = pre.executeQuery();

            int qtd = 0;
            if(rs.next()){
                qtd = rs.getInt(1);
            }
            System.out.println("O usuário " +usuario+" tem "+ qtd+" em empréstimo");
        } catch (Exception e) {
            System.out.println("Não encontramos esse usuário");
            e.printStackTrace();
        }
    }
    public void quantidadeDeUsuariosEmAtraso(){
        String sql = "SELECT id_usuario, COUNT (*) FROM emprestimo WHERE data_efetiva_devolucao IS NULL GROUP BY id_usuario;";
        try(Connection con = con();PreparedStatement pre = con.prepareStatement(sql);){
            if(emprestimo.getDataEfetivaDeDevolucao()==null){
                ResultSet rs = pre.executeQuery();
                while(rs.next()){
                    int id = rs.getInt(1);
                    int livro = rs.getInt(2);
                    System.out.println("O usuário "+id+" tem "+livro+" em atraso");
                }
            }
        } catch (Exception e) {
            System.out.println("Verifique o erro!");
            e.printStackTrace();
        }

    }
}
