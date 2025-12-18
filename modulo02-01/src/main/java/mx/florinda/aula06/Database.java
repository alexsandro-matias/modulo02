package mx.florinda.aula06;

import java.math.BigDecimal;
import java.util.*;

import static mx.florinda.aula06.CategoriaCardapio.*;

public class Database {

    //    HashMap foi escolhido por que, já está sendo associado o código do produto ao Id dele
    private final Map<Long, ItemCardapio> itensPorId = new HashMap<>();
    private final Map<ItemCardapio, BigDecimal> auditoriaPrecos = new IdentityHashMap<>();

    public Database() {
        var refrescoDoChaves = new ItemCardapio(1L, "Refresco do Chaves", "Suco de limão que parece de tamarindo e tem gosto de groselha.", BEBIDAS, new BigDecimal("2.99"), null);
//        Associação propriamente dita para cada item.
        itensPorId.put(refrescoDoChaves.id(), refrescoDoChaves);

        var sanduicheDoChaves = new ItemCardapio(2L, "Sanduíche de Presunto do Chaves", "Sanduíche de presunto simples, mas feito com muito amor.", PRATOS_PRINCIPAIS, new BigDecimal("3.50"), new BigDecimal("2.99"));
        itensPorId.put(sanduicheDoChaves.id(), sanduicheDoChaves);

        var tortaDaDonaFlorinda = new ItemCardapio(5L, "Torta de Frango da Dona Florinda", "Torta de frango com recheio cremoso e massa crocante.", PRATOS_PRINCIPAIS, new BigDecimal("12.99"), new BigDecimal("10.99"));
        itensPorId.put(tortaDaDonaFlorinda.id(), tortaDaDonaFlorinda);

        var pipocaDoQuico = new ItemCardapio(6L, "Pipoca do Quico", "Balde de pipoca preparado com carinho pelo Quico.", PRATOS_PRINCIPAIS, new BigDecimal("4.99"), new BigDecimal("3.99"));
        itensPorId.put(pipocaDoQuico.id(), pipocaDoQuico);

        var aguaDeJamaica = new ItemCardapio(7L, "Água de Jamaica", "Água aromatizada com hibisco e toque de açúcar.", BEBIDAS, new BigDecimal("2.50"), new BigDecimal("2.00"));
        itensPorId.put(aguaDeJamaica.id(), aguaDeJamaica);

        var churrosDoChaves = new ItemCardapio(9L, "Churros do Chaves", "Churros recheados com doce de leite, clássicos e irresistíveis.", SOBREMESA, new BigDecimal("4.99"), new BigDecimal("3.99"));
        itensPorId.put(churrosDoChaves.id(), churrosDoChaves);
    }

    public List<ItemCardapio> listaItensCardapio() {
        return new LinkedList<>(itensPorId.values());
    }

    public Optional<ItemCardapio> itemCardapioPorId(Long id) {
        return Optional.ofNullable(itensPorId.get(id));
    }

    public boolean removeItemCardapio(Long id) {
        ItemCardapio removido = itensPorId.remove(id);
        return removido != null;
    }

    public void descricaoDasCategorias() {

        //Descrever qual Enum será utilizada
        EnumMap<CategoriaCardapio, String> descricao = new EnumMap<>(CategoriaCardapio.class);
        List<ItemCardapio> itemCardapios = listaItensCardapio();

        for (ItemCardapio item : itemCardapios) {
            descricao.put(item.categoria(), item.descricao());
        }

        System.out.println(descricao);
    }

    public boolean alteraPrecoItemCardapio(Long id, BigDecimal novoPreco) {
        ItemCardapio item = itensPorId.get(id);
        if (item == null) return false;
        ItemCardapio itemPrecoAlterado = item.alterarPreco(novoPreco);

        // Como o ID já existe, no momento do put de uma chave existente,
        // o "valor" (conteúdo) é sobrescrito
        itensPorId.put(id, itemPrecoAlterado);
        auditoriaPrecos.put(item, novoPreco);
        return true;
    }

    public void rastroAuditoriaPrecos() {
        System.out.println("\nAuditoria de preços:");
        auditoriaPrecos.forEach((item, preco) -> System.out.printf(" - %s: %s => %s\n", item.nome(), item.preco(), preco));
        System.out.println();
    }

    @Override
    public String toString() {
        return "Database{" + "itensPorId=" + itensPorId + '}';
    }
}

