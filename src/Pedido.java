public class Pedido {

    private Cliente cliente;
    private Produto produto;
    private int quantidadeComprada;
    private double valorTotal;
    private boolean statusFinalizado;

    public Pedido(Cliente cliente, Produto produto, int quantidadeComprada) {
        this.cliente = cliente;
        this.produto = produto;
        this.quantidadeComprada = quantidadeComprada;
        this.statusFinalizado = false;
        this.valorTotal = 0.0;
    }

    public void processarPedido() {
        if (produto.abaterEstoque(quantidadeComprada)) {
            valorTotal = produto.getPreco() * quantidadeComprada;
            statusFinalizado = true;
            System.out.println("Pedido aprovado! Total R$"+valorTotal+" para o cliente "+cliente.getNome());
        } else {
            statusFinalizado = false;
            System.out.println("Pedido recusado: estoque insuficiente de "+produto.getNome());
        }
    }
}
