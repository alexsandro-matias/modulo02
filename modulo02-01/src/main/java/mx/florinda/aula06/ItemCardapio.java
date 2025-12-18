package mx.florinda.aula06;

import java.math.BigDecimal;

public record ItemCardapio(long id, String nome, String descricao, CategoriaCardapio categoria, BigDecimal preco,
                           BigDecimal precoComDesconto) {




    //    Como se trata de um objeto imutável, será necessário retornar um novo objeto com o valor alterado.
    public ItemCardapio alterarPreco(BigDecimal novoPreco) {
        return new ItemCardapio(id, nome, descricao, categoria, novoPreco, precoComDesconto);
    }
}
