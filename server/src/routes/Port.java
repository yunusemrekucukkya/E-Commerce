package routes;

import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.net.InetSocketAddress;


// Driver Class
public class Port {

    public Port (){
        try {
            HttpServer server = HttpServer.create(new InetSocketAddress(8100), 0);
            server.createContext("/", new GetRoute());
            server.setExecutor(null); // Use the default executor
            server.start();

            System.out.println("Server is running on port 8100");

        } catch (IOException e) {
            System.out.println("Error starting the server: " + e.getMessage());
        }

    }
}