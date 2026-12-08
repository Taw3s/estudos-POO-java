package modelos;

// CLASSE FORNECIDA PELA PROFESSORA - NAO PRECISA MEXER
// abstract: nao da para fazer "new Produto(...)". So Remedio ou Cosmetico.
public abstract class Produto {

    private String codigo;
    private String descricao;
    private double precoFornecedor;
    // Composicao: o estoque nasce junto com o produto (new aqui dentro)
    private EstoqueDoProduto estoque;

    public Produto(String codigo, String descricao, double precoFornecedor) {
        this.codigo = codigo;
        this.descricao = descricao;
        this.precoFornecedor = precoFornecedor;
        this.estoque = new EstoqueDoProduto();
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public double getPrecoFornecedor() {
        return precoFornecedor;
    }

    public void setPrecoFornecedor(double precoFornecedor) {
        this.precoFornecedor = precoFornecedor;
    }

    public EstoqueDoProduto getEstoque() {
        return estoque;
    }

    // Sem corpo: cada filho E OBRIGADO a escrever o seu
    public abstract double calcularPrecoVenda();

    public String linhaDeRelatorio() {
        return codigo + " | " + descricao
                + " | Estoque: " + estoque.getQuantidade()
                + " | Preço de venda: " + String.format("R$ %.2f", calcularPrecoVenda());
    }

    @Override
    public String toString() {
        return "Produto{" + "codigo=" + codigo + ", descricao=" + descricao
                + ", precoFornecedor=" + precoFornecedor + ", estoque=" + estoque + '}';
    }
}
