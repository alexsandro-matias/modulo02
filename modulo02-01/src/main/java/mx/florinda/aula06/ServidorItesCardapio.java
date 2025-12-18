package mx.florinda.aula06;

//Infelizmente esse pacote é da sun o que não é muito recomendado
// já que não há uma obrigatoriedade da especificação
// Java para versões posteriores da Java 1.6.
// Toda especificação do Java se representada com java.framework.nomeDaClasse.




import com.sun.net.httpserver.Headers;
import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.file.Files;
import java.nio.file.Path;

//            String json = Files.readString(path);
//            Path path = Path.of("itensCardapio.json");
//        httpServer.createContext("/itensCardapio.json", exchange -> {
//
//        HttpServer httpServer = HttpServer.create(inetSocketAddress, 0);
//        InetSocketAddress inetSocketAddress = new InetSocketAddress(8000);
//    static void main(String[] args) throws IOException {
//Código anterior
public class ServidorItesCardapio {


    static void main(String[] args) throws IOException {
        InetSocketAddress inetSocketAddress = new InetSocketAddress(8000);
        HttpServer httpServer = HttpServer.create(inetSocketAddress, 0);

        httpServer.createContext("/itensCardapio.json", exchange -> {
            Path path = Path.of("itensCardapio.json");
            String json = Files.readString(path);
            byte[] bytes = json.getBytes();

            Headers responseHeaders = exchange.getResponseHeaders();
            responseHeaders.add("Content-type", "application/json; charset=UTF-8");

            exchange.sendResponseHeaders(200, bytes.length);

            OutputStream responseBody = exchange.getResponseBody();
            responseBody.write(bytes);
        });
        System.out.println("Subiu servidor HTTP.");
        httpServer.start();
//        URL http://127.0.0.1:8000/
//        URL http://127.0.0.1:8000/modulo02-01/itensCardapio.json
    }


}


//            byte[] bytes = json.getBytes();
//
//            Headers responseHeaders = exchange.getResponseHeaders();
//            responseHeaders.add("Content-type", "application/json; charset=UTF-8");
//
//            exchange.sendResponseHeaders(200, bytes.length);
//
//            OutputStream responseBody = exchange.getResponseBody();
//            responseBody.write(bytes);
//        });
//
//        System.out.println("Subiu servidor http!");
//        httpServer.start();
//    }
