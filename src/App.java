import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Supermercado mercado = new Supermercado();
        double total = 0;
        int opc;

        do {
            System.out.println("\n=== SUPERMERCADO ===");
            System.out.println("1. Cadastrar Produto");
            System.out.println("2. Listar Produtos");
            System.out.println("3. Comprar Produto");
            System.out.println("0. Finalizar");
            System.out.print("Opção: ");
            opc = sc.nextInt();
            sc.nextLine();

            switch (opc) {

                case 1 -> {
                    System.out.print("Nome: ");
                    String nome = sc.nextLine();
                    System.out.print("Preço: ");
                    double preco = sc.nextDouble();
                    System.out.print("Quantidade: ");
                    int qtd = sc.nextInt();
                    sc.nextLine();
                    mercado.cadastrarProduto(new ProdutoComum(nome, preco, qtd));
                }

                case 2 -> mercado.listarProdutos();

                case 3 -> {
                    System.out.print("Nome do produto: ");
                    String busca = sc.nextLine();

                    Produto p = mercado.buscar(busca); 

                    if (p != null) {
                        System.out.print("Quantidade: ");
                        int q = sc.nextInt();
                        sc.nextLine();

                        if (q <= p.getQuantidade()) {
                            p.removerEstoque(q);
                            total += p.calcularPrecoFinal() * q;
                            System.out.println("Compra realizada!");
                        } else {
                            System.out.println("Estoque insuficiente!");
                        }
                    } else {
                        System.out.println("Produto não encontrado!");
                    }
                }

                case 0 -> System.out.println("\nFinalizando compra...");

                default -> System.out.println("Opção inválida!");
            }

        } while (opc != 0);

        System.out.println("\nTOTAL A PAGAR: R$ " + total);
        System.out.println("Volte sempre!");
    }
}
