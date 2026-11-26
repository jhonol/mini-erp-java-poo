public class Produto {

    private String nome;
    private double preco;
    private int quantidadeEmEstoque;
    private int codigo;
    public Produto(String nome, double preco, int estoqueInicial, int codigo) {
        this.nome = nome;
        this.codigo = codigo;
        if (preco>=0) {
            this.preco = preco;
        } else {
            System.out.println("Preço Inválido");
        }
        if (estoqueInicial >= 0) {
            this.quantidadeEmEstoque = estoqueInicial;
        } else {
            this.quantidadeEmEstoque = 0;
        }
    }
    public int adicionarEstoque(int quantidade) {
        if (quantidade > 0) {
            quantidadeEmEstoque += quantidade;
        } else {
            System.out.println("Valor Indísponivel");
        }
        return quantidadeEmEstoque;
    }
    public boolean vender(int quantidade) {
        if (quantidadeEmEstoque >= quantidade) {
            quantidadeEmEstoque -= quantidade;
            return true;
        } else {
            System.out.println("Quantidade Indísponivel no estoque");
            return false;
        }
    }
    public boolean abaterEstoque(int quantidade) {
        if (quantidade>0 && quantidadeEmEstoque>=quantidade) {
            quantidadeEmEstoque -= quantidade;
            return true;
        } else {
            System.out.println("Não é possível abater estoque!");
            return false;
        }
    }
    public double darDesconto(double porcentagem) {
        if (porcentagem>=1.0 && porcentagem<=50.0) {
            double valorDesconto = preco * (porcentagem/100);
            preco -=valorDesconto;
        } else {
            System.out.println("Valor de Desconto inválido");
        }
        return porcentagem;
    }
    public String getNome() {
        return nome;
    }
    public double getPreco() {
        return preco;
    }
    public int getQuantidadeEmEstoque() {
        return quantidadeEmEstoque;
    }
    public int getCodigo() {
        return codigo;
    }
}

