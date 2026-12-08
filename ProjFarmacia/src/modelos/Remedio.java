package modelos;

/*
 * PASSO 1 - VOCE ESCREVE
 *
 * classe Remedio herda de Produto
 *     atributos privados: principioAtivo (texto), exigeReceita (sim/nao)
 *
 *     construtor recebe: codigo, descricao, precoFornecedor, principioAtivo, exigeReceita
 *         manda os 3 primeiros pro pai (super)
 *         guarda os 2 ultimos
 *
 *     getters e setters dos 2 atributos
 *
 *     calcularPrecoVenda: preco do fornecedor + 20%
 *         (o atributo e private no pai: como voce pega ele?)
 *
 *     linhaDeRelatorio: "Remédio | " + linha do pai + " | Princípio ativo: ... | Receita: sim/não"
 *
 *     toString
 *
 * Saida esperada:
 * Remédio | 001 | Dipirona 500mg | Estoque: 25 | Preço de venda: R$ 12,00 | Princípio ativo: dipirona | Receita: não
 *
 * OBS: quando voce colocar "extends Produto", o NetBeans vai sublinhar de
 * vermelho ate voce escrever o construtor e o calcularPrecoVenda(). E normal.
 */
public class Remedio extends Produto {

    private String principioAtivo;
    private boolean exigeReceita;

    public Remedio(int codigo, String descricao, double precoFornecedor, String principioAtivo, boolean exigeReceita) {
        super(codigo, descricao, precoFornecedor); 
        this.principioAtivo = principioAtivo;
        this.exigeReceita = exigeReceita;
    }

    public String getPrincipioAtivo() {
        return principioAtivo;
    }

    public boolean getExigeReceita() {
        return exigeReceita;
    }

    @Override
    public double calcularPrecoVenda() {
        return getPrecoFornecedor() * 1.10;
    }
    
    @Override
    public String linhaDeRelatorio() {
        return "Remédio | " + super.linhaDeRelatorio()
            + " | Princípio ativo: " + principioAtivo
            + " | Receita: " + (exigeReceita ? "sim" : "não");
}
}

