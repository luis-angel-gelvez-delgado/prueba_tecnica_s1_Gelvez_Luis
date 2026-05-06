package inventario;

public class Producto {

    // Atributos: son las características de cada producto
    private int id;
    private String nombre;
    private double precio;
    private int cantidadStock;

    // Constructor: es el método que se llama cuando creamos un producto nuevo
    public Producto(int id, String nombre, double precio, int cantidadStock) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.cantidadStock = cantidadStock;
    }

    // Getters: métodos para leer los valores privados desde afuera
    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public double getPrecio() { return precio; }
    public int getCantidadStock() { return cantidadStock; }

    // Setters: métodos para modificar los valores
    public void setPrecio(double precio) { this.precio = precio; }
    public void setCantidadStock(int cantidadStock) { this.cantidadStock = cantidadStock; }

    // toString: define cómo se "muestra" un producto cuando lo imprimimos
    @Override
    public String toString() {
        return "ID: " + id +
               " | Nombre: " + nombre +
               " | Precio: $" + precio +
               " | Stock: " + cantidadStock;
    }
}