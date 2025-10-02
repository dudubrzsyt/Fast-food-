package fastfood;

import java.util.ArrayList;
import java.util.List;

public class ProdutoCRUD {
    private List<Produto> produtos = new ArrayList<>();

    // CREATE
    public void adicionarProduto(Produto produto) {
        produtos.add(produto);
        System.out.println("Produto adicionado: " + produto);
    }

    // READ
    public void listarProdutos() {
        if (produtos.isEmpty()) {
            System.out.println("Nenhum produto cadastrado.");
        } else {
            produtos.forEach(System.out::println);
        }
    }

    // UPDATE
    public void atualizarProduto(int id, String novoNome, double novoPreco) {
        for (Produto p : produtos) {
            if (p.getId() == id) {
                p.setNome(novoNome);
                p.setPreco(novoPreco);
                System.out.println("Produto atualizado: " + p);
                return;
            }
        }
        System.out.println("Produto não encontrado.");
    }

    // DELETE
    public void removerProduto(int id) {
        produtos.removeIf(p -> p.getId() == id);
        System.out.println("Produto removido com id: " + id);
    }
}
