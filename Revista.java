// Revista também herda de ItemBiblioteca, mas tem edição no lugar do autor.
public class Revista extends ItemBiblioteca {

    private int edicao;

    public Revista(String titulo, int anoPublicacao, int edicao) {
        super(titulo, anoPublicacao);
        this.edicao = edicao;
    }

    public int getEdicao() {
        return edicao;
    }

    // Revista só pode ficar emprestada por 7 dias
    @Override
    public int getPrazoEmprestimoDias() {
        return 7;
    }

    @Override
    public String getDescricao() {
        return "Revista: " + getTitulo() + ", edição " + edicao + " (" + getAnoPublicacao() + ")";
    }
}
