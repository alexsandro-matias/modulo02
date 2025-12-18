package mx.florinda.aula02;

import java.util.List;

public class MainClass {
    static void main(String[] args) {

        Database database = new Database();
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

//        List<ItemCardapio> itensFiltrados = itens.stream().filter(item -> item.nome().length() > 10).filter(item -> item.preco().compareTo(new BigDecimal("3")) > 0).toList();
//        System.out.println(itensFiltrados);


    }
}
