// Programa principal: cria um livro e uma revista e mostra o catálogo.
public class App {

    public static void main(String[] args) {

        // Um vetor com os itens da biblioteca (livro e revista juntos,
        // porque os dois são ItemBiblioteca)
        ItemBiblioteca[] itens = {
            new Livro("Clean Code", 2008, "Robert C. Martin"),
            new Revista("Java Magazine", 2024, 123)
        };

        System.out.println("=== Catálogo da biblioteca ===");

        for (ItemBiblioteca item : itens) {
            System.out.println(item.getDescricao());
            System.out.println("Prazo de empréstimo: " + item.getPrazoEmprestimoDias() + " dias");

            item.emprestar();
            System.out.println("Status após empréstimo: " + (item.isEmprestado() ? "emprestado" : "disponível"));

            item.devolver();
            System.out.println("Status final: " + (item.isEmprestado() ? "emprestado" : "disponível"));
            System.out.println();
        }
    }
}
