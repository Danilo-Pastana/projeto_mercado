import java.util.ArrayList;

public class Supermercado {
    private ArrayList<Produto> produtos = new ArrayList<>();

    public void cadastrarProduto(Produto p) {
        produtos.add(p);
    }

    public Produto buscar(String nome) {
        for (Produto p : produtos) {
            if (p.getNome().equalsIgnoreCase(nome)) {
                return p; 
            }
        }
        return null; 
    }

    public void listarProdutos() {
        System.out.println("\n--- Produtos Disponíveis ---");
        for (Produto p : produtos) {
            System.out.println(p);
        }
    }
}
