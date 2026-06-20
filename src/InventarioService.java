import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class InventarioService {
    private final InventarioRepository repository;
    private final List<Producto> productos;

    public InventarioService() {
        this.repository = new InventarioRepository();
        this.productos = repository.cargarTodos();
    }

    public List<Producto> obtenerTodos() {
        return productos;
    }

    public Optional<Producto> obtenerPorId(String id) {
        return productos.stream().filter(p -> p.getId().equals(id)).findFirst();
    }

    public Producto crearProducto(String nombre, int stock, double precio) {
        Producto nuevo = new Producto(UUID.randomUUID().toString().substring(0, 8), nombre, stock, precio);
        productos.add(nuevo);
        repository.guardarTodos(productos);
        return nuevo;
    }

    public boolean actualizarStock(String id, int nuevoStock) {
        Optional<Producto> productoOpt = obtenerPorId(id);
        if (productoOpt.isPresent()) {
            productoOpt.get().setStock(nuevoStock);
            repository.guardarTodos(productos);
            return true;
        }
        return false;
    }
}