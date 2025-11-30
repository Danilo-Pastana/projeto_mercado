public abstract class Produto {
    private String nome;
    private double preco;
    private int quantidade;

    public Produto(String nome, double preco, int quantidade) {
        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
    }

    public String getNome() { return nome; }
    public double getPreco() { return preco; }
    public int getQuantidade() { return quantidade; }

    public void removerEstoque(int q) {
        if (q <= quantidade) quantidade -= q;
    }

    public abstract double calcularPrecoFinal();

    @Override
    public String toString() {
        return nome + " | R$ " + calcularPrecoFinal() + " | Estoque: " + quantidade;
    }
}
