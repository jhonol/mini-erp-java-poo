public class Main {
    public static void main(String[] args) {
        var cliente1 = new Cliente("Maria", "mariarosario@gmail.com");
        var produto1 = new Produto("Notebook", 2.500, 5,10);
        var produto2 = new Produto("Mouse", 100,2,5);
        Pedido meuPedido = new Pedido(cliente1,produto1, 3);
        Pedido meuPedido1 = new Pedido(cliente1,produto2,5);
        produto1.darDesconto(10);

        meuPedido.processarPedido();
        meuPedido1.processarPedido();


        System.out.println(produto1.getQuantidadeEmEstoque());
        System.out.println(produto2.getQuantidadeEmEstoque());

    }
}
