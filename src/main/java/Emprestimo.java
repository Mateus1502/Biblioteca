import java.util.Date;
public class Emprestimo {
    private int id;
    private int usuarioId;
    private int livroId;
    private Date dataDoEmprestimo;
    private Date dataPrevistaDeDevoulucao;
    private Date dataEfetivaDeDevolucao;

    public Date getDataDoEmprestimo() {
        return dataDoEmprestimo;
    }

    public void setDataDoEmprestimo(Date dataDoEmprestimo) {
        this.dataDoEmprestimo = dataDoEmprestimo;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getUsuarioId() {
        return usuarioId;
    }

    public void setUsuarioId(int usuarioId) {
        this.usuarioId = usuarioId;
    }

    public int getLivroId() {
        return livroId;
    }

    public void setLivroId(int livroId) {
        this.livroId = livroId;
    }

    public Date getDataEfetivaDeDevolucao() {
        return dataEfetivaDeDevolucao;
    }

    public Date getDataPrevistaDeDevoulucao() {
        return dataPrevistaDeDevoulucao;
    }

    public void setDataEfetivaDeDevolucao(Date dataEfetivaDeDevolucao) {
        this.dataEfetivaDeDevolucao = dataEfetivaDeDevolucao;
    }

    public void setDataPrevistaDeDevoulucao(Date dataPrevistaDeDevoulucao) {
        this.dataPrevistaDeDevoulucao = dataPrevistaDeDevoulucao;
    }
}
