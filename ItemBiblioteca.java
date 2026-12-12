// Classe mãe de tudo que pode ser emprestado
// Livro e Revista herdam dela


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


    //empresta o item, se estiver disponível
    public void emprestar() {
        if (emprestado) {
            System.out.println("Esse item já está emprestado!");
        } else {
            emprestado = true;
        }
    }


    //devolve o item pra biblioteca
    public void devolver() {
        emprestado = false;
    }


    //cada tipo de item tem seu prazo e sua descricao
    // por isso sao abstratos
    public abstract int getPrazoEmprestimoDias();

    public abstract String getDescricao();
}
