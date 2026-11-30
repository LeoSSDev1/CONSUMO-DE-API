package br.edu.fatecpg.cotacao;

/** Model: dados de uma cotação já convertidos do JSON. */
public record Cotacao(String par, String nome, String compra, String venda,
                      String maxima, String minima, String variacaoPct, String data) {

    @Override
    public String toString() {
        return """
                \n=== %s ===
                Par:        %s
                Compra:     %s
                Venda:      %s
                Máxima:     %s
                Mínima:     %s
                Variação:   %s%%
                Atualizado: %s""".formatted(nome, par, compra, venda, maxima, minima, variacaoPct, data);
    }
}
