package modelos;

// CLASSE FORNECIDA PELA PROFESSORA - NAO PRECISA MEXER
public class EstoqueDoProduto {

    private int quantidade;
    private int quantidadeMinima;

    public EstoqueDoProduto() {
        this.quantidade = 0;
        this.quantidadeMinima = 10;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public int getQuantidadeMinima() {
        return quantidadeMinima;
    }

    public void setQuantidadeMinima(int quantidadeMinima) {
        this.quantidadeMinima = quantidadeMinima;
    }

    public void aumentarQuantidade(int quantidade) {
        this.quantidade += quantidade;
    }

    public String diminuirQuantidade(int quantidade) {
        if (quantidade <= this.quantidade) {
            this.quantidade -= quantidade;
            if (this.quantidade == 0)
                return "Quantidade retirada! Estoque esgotado!";
            else if (this.quantidade == quantidadeMinima)
                return "Quantidade retirada! Quantidade mínima atingida!!";
            else if (this.quantidade < quantidadeMinima)
                return "Quantidade retirada! Quantidade abaixo da mínima!!";
            else
                return "Quantidade retirada!";
        }
        return "Quantidade insuficiente em estoque.";
    }

    @Override
    public String toString() {
        return "EstoqueDoProduto{" + "quantidade=" + quantidade
                + ", quantidadeMinima=" + quantidadeMinima + '}';
    }
}
