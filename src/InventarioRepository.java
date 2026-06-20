import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class InventarioRepository {
    private final String ARCHIVO = "inventario.json";

    @SuppressWarnings("unchecked")
    public List<Producto> cargarTodos() {
        File file = new File(ARCHIVO);
        if (!file.exists()) return new ArrayList<>();
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            return (List<Producto>) ois.readObject();
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }

    public void guardarTodos(List<Producto> productos) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(ARCHIVO))) {
            oos.writeObject(productos);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}