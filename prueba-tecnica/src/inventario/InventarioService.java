package inventario;

import java.util.ArrayList;
import java.util.List;

public class InventarioService {

    private List<Producto> productos = new ArrayList<>();
    private int contadorId = 1;

    public void registrarProducto(String nombre, double precio, int stock) {
        Producto nuevo = new Producto(contadorId, nombre, precio, stock);
        productos.add(nuevo);
        contadorId++;
        System.out.println("[OK] Producto registrado con ID: " + nuevo.getId());
    }

    public void listarProductos() {
        if (productos.isEmpty()) {
            System.out.println("No hay productos registrados.");
            return;
        }
        System.out.println("\n-- Lista de productos --");
        for (Producto p : productos) {
            System.out.println(p);
        }
    }

    public Producto buscarPorId(int id) {
        for (Producto p : productos) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    public void actualizarProducto(int id, double nuevoPrecio, int nuevoStock) {
        Producto p = buscarPorId(id);
        if (p == null) {
            System.out.println("[X] Producto con ID " + id + " no encontrado.");
            return;
        }
        p.setPrecio(nuevoPrecio);
        p.setCantidadStock(nuevoStock);
        System.out.println("[OK] Producto actualizado: " + p);
    }

    public void eliminarProducto(int id) {
        Producto p = buscarPorId(id);
        if (p == null) {
            System.out.println("[X] Producto con ID " + id + " no encontrado.");
            return;
        }
        productos.remove(p);
        System.out.println("[OK] Producto con ID " + id + " eliminado.");
    }
}