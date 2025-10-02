package fastfood;

public class Main {
    public static void main(String[] args) {
        ProdutoCRUD crud = new ProdutoCRUD();

        // CREATE
        crud.adicionarProduto(new Produto(1, "X-Burger", 15.00));
        crud.adicionarProduto(new Produto(2, "Batata Frita", 10.00));

        // READ
        crud.listarProdutos();

        // UPDATE
        crud.atualizarProduto(1, "X-Bacon", 20.00);

        // DELETE
        crud.removerProduto(2);

        // READ novamente
        crud.listarProdutos();
    }
}
