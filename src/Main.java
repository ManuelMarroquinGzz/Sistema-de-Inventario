import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;

public class Main {
    public static void main(String[] args) {
        try {
            int puerto = 8080;
            HttpServer server = HttpServer.create(new InetSocketAddress(puerto), 0);
            server.createContext("/api", new InventarioController());
            server.setExecutor(null);
            
            System.out.println("Servidor Backend de Java activo en el puerto: " + puerto);
            server.start();
        } catch (Exception e) {
            System.err.println("Error al iniciar el servidor: " + e.getMessage());
        }
    }
}