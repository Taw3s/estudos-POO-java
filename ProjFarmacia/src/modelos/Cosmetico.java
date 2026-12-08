package modelos;

/*
 * PASSO 2 - VOCE ESCREVE (quase igual ao Remedio)
 *
 * classe Cosmetico herda de Produto
 *     atributos privados: marca, tipoPele (textos)
 *     construtor com super(...)
 *     getters e setters
 *     calcularPrecoVenda: preco do fornecedor + 30%
 *     linhaDeRelatorio: "Cosmético | " + linha do pai + " | Marca: ... | Pele: ..."
 *     toString
 *
 * Saida esperada:
 * Cosmético | 002 | Protetor Solar FPS 50 | Estoque: 8 | Preço de venda: R$ 52,00 | Marca: SolBem | Pele: oleosa
 */
package modelos;

public class Cosmetico extends Produto {
    private String marca;
    private String tipoPele;
    
    public Cosmetico(String codigo, String descricao, double precoFornecedor, String marca, String tipoPele) {
        super(codigo, descricao, precoFornecedor);
        this.marca = marca;
        this.tipoPele = tipoPele;
    }
    
    public String getMarca() {
        return marca;
    }

    public String getTipoPele() {
        return tipoPele;
    }
    
    public void setMarca(String marca) {
        this.marca = marca;
    }
    
    public void setTipoPele(String tipoPele) {
        this.tipoPele = tipoPele;
    }
    
    @Override
    public double calcularPrecoVenda() {
        return getPrecoFornecedor() * 1.30;
    }
    
    @Override
    public String toString() {
        return super.toString().replace("Produto{", "Cosmetico{")
            + ", marca=" + marca
            + ", tipoPele=" + tipoPele;
    }
    
    @Override 
    public String linhaDeRelatorio() {
        return "Cosmético | " + super.linhaDeRelatorio() + " | Marca: " + marca + " | Pele: " + tipoPele;
    }
}

