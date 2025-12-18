package mx.florinda.aula02;

import java.math.BigDecimal;

public record ItemCardapio(long id, String nome, String descricao, CategoriaCardapio categoria, BigDecimal preco,
                           BigDecimal precoComDesconto) {
}
