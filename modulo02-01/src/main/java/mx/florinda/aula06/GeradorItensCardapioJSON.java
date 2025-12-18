package mx.florinda.aula06;

import com.google.gson.Gson;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class GeradorItensCardapioJSON {
    static void main(String[] args) throws IOException {
        Database database = new Database();
        database.listaItensCardapio();

        Gson gson = new Gson();
        String json = gson.toJson(database);
//        System.out.println(json);

//        Salvando num arquivo

        Path path = Path.of("itensCardapio.json");
        Files.writeString(path,json);

//        O arquivo foi gerado no diretório raiz do projeto.
//        O próximo objetivo é realizar a consulta desssas informações através de um servidor.
//        Antes do Java 18 a forma de subir um servidor é através de código.
//        Agora existe um comando interno na JVM que já abstrai essa programação
//        PS C:\pos-graduacao-java-elite\codigos> jwebserver
//        Binding to loopback by default. For all interfaces use "-b 0.0.0.0" or "-b ::".
//                Serving C:\Users\almei\OneDrive\Área de Trabalho\pos-graduacao-java-elite\codigos and subdirectories on 127.0.0.1 port 8000
//        URL http://127.0.0.1:8000/
//        URL http://127.0.0.1:8000/itensCardapio
//        127.0.0.1 - - [17/dez./2025:19:27:23 -0300] "GET / HTTP/1.1" 200 -
//                127.0.0.1 - - [17/dez./2025:19:27:24 -0300] "GET /favicon.ico HTTP/1.1" 200 -
//                127.0.0.1 - - [17/dez./2025:19:27:26 -0300] "GET /modulo02-01/ HTTP/1.1" 200 -

    }
}
