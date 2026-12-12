// Livro herda de ItemBiblioteca e tem o autor como informação a mais.
public class Livro extends ItemBiblioteca {

    private String autor;

    public Livro(String titulo, int anoPublicacao, String autor) {
        super(titulo, anoPublicacao); // chama o construtor da classe mãe
        this.autor = autor;
    }

    public String getAutor() {
        return autor;
    }

    // Livro pode ficar emprestado por 14 dias
    @Override
    public int getPrazoEmprestimoDias() {
        return 14;
    }

    @Override
    public String getDescricao() {
        return "Livro: " + getTitulo() + ", de " + autor + " (" + getAnoPublicacao() + ")";
    }
}
