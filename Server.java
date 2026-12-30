/*Create a simple HTTP server in Java */

import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpExchange;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;

public class Server{
  public static void main(String[] args) throws IOException {
    HttpServer server = HttpServer.create(new InetSocketAddress(8081), 0);

    server.createContext("/", new MyHandler());
    server.setExecutor(null); // creates a default executor
    server.start();
    System.out.println("Server started on port 8081");
  }

  static class MyHandler implements HttpHandler{
    @Override
    public void handle(HttpExchange exchange) throws IOException{
      String response = "Hello from Java HTTP Server!";
      exchange.sendResponseHeaders(200, response.length());

      try(OutputStream os = exchange.getResponseBody()){
        System.out.println( "-----------------\n" +
          "RequestURI: " + exchange.getRequestURI() + 
          "\n RequestMethod: " + exchange.getRequestMethod() +
          "\n RemoteAddr: " + exchange.getRemoteAddress() +
          "\n LocalAddr: " + exchange.getLocalAddress() +
          "\n ResponseCode: " + exchange.getResponseCode() +
          "\n Protocall: " + exchange.getProtocol()
        );
        os.write(response.getBytes());
      }
    }
  }
  
}
