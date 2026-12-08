package modelos;

/*
 * PASSO 3 - VOCE ESCREVE (a parte nova: agregacao com LISTA)
 *
 * classe Fornecedor
 *     atributos privados: cnpj, nome, telefone (textos)
 *                         produtos (lista de Produto)
 *
 *     construtor recebe SO cnpj, nome, telefone
 *         a lista NAO vem no construtor: ela nasce vazia aqui dentro
 *
 *     getters e setters (cnpj, nome, telefone)
 *
 *     adicionarProduto(Produto p): coloca p na lista
 *
 *     retornarProdutos():
 *         se a lista esta vazia -> retorna "Fornecedor sem produtos cadastrados."
 *         senao -> junta a linhaDeRelatorio() de cada produto, uma por linha ("\n")
 *
 *     linhaDeRelatorio(): cnpj | nome | telefone | quantidade de produtos (tamanho da lista)
 *
 *     toString
 *
 * Por que e agregacao? Os produtos sao criados FORA (no formulario) e so
 * depois entram na lista. Se o fornecedor sumir, os produtos continuam.
 */
public class Fornecedor {

}
