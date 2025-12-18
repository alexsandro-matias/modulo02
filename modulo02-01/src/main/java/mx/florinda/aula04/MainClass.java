package mx.florinda.aula04;

import java.util.List;

public class MainClass {
    static void main(String[] args) {

        Database database = new Database();
        System.out.println(database);
        List<ItemCardapio> itens = database.listaItensCardapio();

//        System.out.println(itens.size());
//        ItemCardapio iten = itens.get(0);
//        itens.remove(iten);

//        for (ItemCardapio item : itens) {
//            System.out.println(item);
//        }
//        Gson gson = new Gson();

//        verificando quais as categorias distintas no cardápio
//        Set<CategoriaCardapio> categoriasUnicas = new HashSet<>();
//        Set<CategoriaCardapio> categoriasUnicas = new TreeSet<>();
//        for (ItemCardapio item : itens) {
//            CategoriaCardapio categoria = item.categoria();
//            categoriasUnicas.add(categoria);
//        }
//
//        for (CategoriaCardapio categorias : categoriasUnicas) {
//            System.out.println(categorias);
//        }

//        Map<CategoriaCardapio, Integer> itensPorCategoria = new HashMap<>();
//        Map<CategoriaCardapio, Integer> itensPorCategoria = new LinkedHashMap<>();
//        Map<CategoriaCardapio, Integer> itensPorCategoria = new TreeMap<>();
//        for (ItemCardapio item : itens) {
//            CategoriaCardapio categoria = item.categoria();
//            if (!itensPorCategoria.containsKey(categoria)) {
//                itensPorCategoria.put(categoria, 1);
//            } else {
//                Integer quantidadeAnterior = itensPorCategoria.get(categoria);
//                itensPorCategoria.put(categoria, quantidadeAnterior + 1);
//            }
//        }
//        System.out.println(itensPorCategoria);
//

//        HistoricoVisualizacao historico = new HistoricoVisualizacao(database);
//
//        historico.registrarVisualizacao(1L);
//        historico.registrarVisualizacao(2L);
//        historico.registrarVisualizacao(3L);
//
//        historico.listarVisualizacoes();
//        historico.mostrarTotalItensVisualizados();
//
//        database.removeItemCardapio(1L);
//        System.out.println(database);


    }
}
