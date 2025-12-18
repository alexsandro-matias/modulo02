package mx.florinda.aula06;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class HistoricoVisualizacao {

    private final Database database;
    // Associar uma data e hora de quando o item foi visualizado.
    Map<ItemCardapio, LocalDateTime> visualizacoes = new HashMap<>();


    public HistoricoVisualizacao(Database database) {
        this.database = database;
    }

    public void registrarVisualizacao(Long itemId) {
        Optional<ItemCardapio> optionalItemCardapio = database.itemCardapioPorId(itemId);
        if (optionalItemCardapio.isEmpty()) {
            System.out.println("Item de id " + itemId + " não encontrado");
            return;
        }

        ItemCardapio itemCardapio = optionalItemCardapio.get();
        LocalDateTime agora = LocalDateTime.now();
        visualizacoes.put(itemCardapio, agora);
        System.out.println(itemCardapio.nome() + " visualizado em: " + agora);
    }


    public void listarVisualizacoes() {
        System.out.println("Total de itens visualizados. " + visualizacoes.size());
        System.out.println();
    }

    public void mostrarTotalItensVisualizados() {
        if (visualizacoes.isEmpty()) {
            System.out.println("Nenhum item foi visualizado ainda");
        } else {
            visualizacoes.forEach((item, hora) -> System.out.println(item + " em " + hora));
        }
    }
}
