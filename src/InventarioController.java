import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import java.io.IOException;
import java.io.OutputStream;
import java.net.URI;
import java.util.List;
import java.util.Optional;

public class InventarioController implements HttpHandler {
    private final InventarioService service = new InventarioService();

    @Override
    public void handle(HttpExchange exchange) throws IOException {
        String method = exchange.getRequestMethod();
        URI uri = exchange.getRequestURI();
        String path = uri.getPath();

        exchange.getResponseHeaders().set("Content-Type", "application/json");
        exchange.getResponseHeaders().set("Access-Control-Allow-Origin", "*");

        try {
            if ("GET".equals(method) && "/api/productos".equals(path)) {
                handleGetProductos(exchange);
            } else if ("POST".equals(method) && "/api/productos".equals(path)) {
                handlePostProducto(exchange);
            } else {
                enviarRespuesta(exchange, 404, "{\"error\":\"Ruta no encontrada\"}");
            }
        } catch (Exception e) {
            enviarRespuesta(exchange, 500, "{\"error\":\"Error interno del servidor\"}");
        }
    }

    private void handleGetProductos(HttpExchange exchange) throws IOException {
        List<Producto> lista = service.obtenerTodos();
        StringBuilder json = new StringBuilder("[");
        for (int i = 0; i < lista.size(); i++) {
            json.append(lista.get(i).toJson());
            if (i < lista.size() - 1) json.append(",");
        }
        json.append("]");
        enviarRespuesta(exchange, 200, json.toString());
    }

    private void handlePostProducto(HttpExchange exchange) throws IOException {
        service.crearProducto("Producto Muestra", 50, 199.99);
        enviarRespuesta(exchange, 201, "{\"mensaje\":\"Producto de prueba creado con exito\"}");
    }

    private void enviarRespuesta(HttpExchange exchange, int statusCode, String response) throws IOException {
        byte[] bytes = response.getBytes("UTF-8");
        exchange.sendResponseHeaders(statusCode, bytes.length);
        try (OutputStream os = exchange.getResponseBody()) {
            os.write(bytes);
        }
    }
}