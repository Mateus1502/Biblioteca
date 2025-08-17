import java.sql.SQLException;

public class Main {
    public static void main(String[] args) throws SQLException {
        ConnectionFactory.getInstance();
        LivroDAO livro = new LivroDAO();
        EmprestimoDAO emprestado = new EmprestimoDAO();
        emprestado.quantidadeDeUsuariosEmAtraso();
        //emprestado.quantidadeDeLivrosComUsuario(2);
        //livro.obterTodos();
    }
}
