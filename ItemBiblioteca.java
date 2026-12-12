// Classe mãe de tudo que pode ser emprestado na biblioteca.
// Livro e Revista herdam dela.
public abstract class ItemBiblioteca {

    private String titulo;
    private int anoPublicacao;
    private boolean emprestado;

    public ItemBiblioteca(String titulo, int anoPublicacao) {
        this.titulo = titulo;
        this.anoPublicacao = anoPublicacao;
        this.emprestado = false; // começa disponível
    }

    public String getTitulo() {
        return titulo;
    }

    public int getAnoPublicacao() {
        return anoPublicacao;
    }

    public boolean isEmprestado() {
        return emprestado;
    }

    // Empresta o item, se ele estiver disponível
    public void emprestar() {
        if (emprestado) {
            System.out.println("Esse item já está emprestado!");
        } else {
            emprestado = true;
        }
    }

    // Devolve o item pra biblioteca
    public void devolver() {
        emprestado = false;
    }

    // Cada tipo de item tem seu prazo e sua descrição,
    // por isso esses métodos são abstratos (quem herda é que define).
    public abstract int getPrazoEmprestimoDias();

    public abstract String getDescricao();
}
