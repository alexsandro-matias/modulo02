package mx.florinda.aula06;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class MainClienteDoServidorCardapio {


    static void main(String[] args) throws Exception {

//        URL url = new URL("https://viacep.com.br/ws/01001000/json/");
//        Abre uma conexão de rede.
//        URLConnection urlConnection = url.openConnection();
//
//        // Classe abstrata de explica o fluxo de dados - classe abstrata.
//        // Esse dados podem vir da rede, arquivo, teclado ou banco de dados
//        InputStream inputStream = urlConnection.getInputStream();
//
//        // Lendo as linhas do fluxo de dados vindo do json oriundo da rede.

//        Para redução do código (Duas linhas) - Já se pode usar um método que já cria o inputStream diretamente. Isso faz o openConnection. Ou seja,
//         a leitura diretamente da URL e retorna o InputStream sem abrir necessidade de uma Classe URLConnection
//        try (Scanner scanner = new Scanner(url.openStream())) {
//            while (scanner.hasNext()) { 
//                String cadaLinha = scanner.nextLine();
//                System.out.println(cadaLinha);
//            }
//        } 


//        Com o Java 11 foi possível implementar o manunseio de URL de forma mais flexível para imagens, portas e recursos.

//        URI uri = URI.create("https://viacep.com.br/ws/01001000/json/");
        URI uri = URI.create("http://127.0.0.1:8000/itensCardapio.json");

        try (HttpClient httpClient = HttpClient.newHttpClient()) {
            HttpRequest httpRequest = HttpRequest.newBuilder(uri).build();
            HttpResponse<String> httpResponse = httpClient.send(httpRequest, HttpResponse.BodyHandlers.ofString());
            System.out.println(httpResponse.statusCode());
            System.out.println(httpResponse.body());
        }
    }
}