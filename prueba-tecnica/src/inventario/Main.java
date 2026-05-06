package inventario;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    private static Scanner scanner = new Scanner(System.in);
    private static InventarioService servicio = new InventarioService();

    public static void main(String[] args) {
        int opcion = -1;

        while (opcion != 6) {
            mostrarMenu();
            opcion = leerEntero("Elige una opcion: ");

            switch (opcion) {
                case 1 -> registrar();
                case 2 -> servicio.listarProductos();
                case 3 -> buscar();
                case 4 -> actualizar();
                case 5 -> eliminar();
                case 6 -> System.out.println("Hasta luego.");
                default -> System.out.println("[!] Opcion no valida. Intenta de nuevo.");
            }
        }
    }

    private static void mostrarMenu() {
        System.out.println("\n+==========================+");
        System.out.println("|  GESTION DE INVENTARIO   |");
        System.out.println("+==========================+");
        System.out.println("| 1. Registrar producto    |");
        System.out.println("| 2. Listar productos      |");
        System.out.println("| 3. Buscar por ID         |");
        System.out.println("| 4. Actualizar producto   |");
        System.out.println("| 5. Eliminar producto     |");
        System.out.println("| 6. Salir                 |");
        System.out.println("+==========================+");
    }

    private static void registrar() {
        System.out.print("Nombre del producto: ");
        String nombre = scanner.nextLine().trim();

        if (nombre.isEmpty()) {
            System.out.println("[X] El nombre no puede estar vacio.");
            return;
        }

        double precio = leerDecimalPositivo("Precio: ");
        int stock = leerEnteroNoNegativo("Stock: ");

        servicio.registrarProducto(nombre, precio, stock);
    }

    private static void buscar() {
        int id = leerEntero("ID a buscar: ");
        Producto p = servicio.buscarPorId(id);
        if (p == null) {
            System.out.println("[X] Producto no encontrado.");
        } else {
            System.out.println("[OK] Encontrado: " + p);
        }
    }

    private static void actualizar() {
        int id = leerEntero("ID a actualizar: ");
        double precio = leerDecimalPositivo("Nuevo precio: ");
        int stock = leerEnteroNoNegativo("Nuevo stock: ");
        servicio.actualizarProducto(id, precio, stock);
    }

    private static void eliminar() {
        int id = leerEntero("ID a eliminar: ");
        servicio.eliminarProducto(id);
    }

    private static int leerEntero(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                int valor = scanner.nextInt();
                scanner.nextLine();
                return valor;
            } catch (InputMismatchException e) {
                System.out.println("[X] Debes ingresar un numero entero.");
                scanner.nextLine();
            }
        }
    }

    private static double leerDecimalPositivo(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                double valor = scanner.nextDouble();
                scanner.nextLine();
                if (valor <= 0) {
                    System.out.println("[X] El precio debe ser mayor que cero.");
                } else {
                    return valor;
                }
            } catch (InputMismatchException e) {
                System.out.println("[X] Debes ingresar un numero valido.");
                scanner.nextLine();
            }
        }
    }

    private static int leerEnteroNoNegativo(String mensaje) {
        while (true) {
            int valor = leerEntero(mensaje);
            if (valor < 0) {
                System.out.println("[X] El stock no puede ser negativo.");
            } else {
                return valor;
            }
        }
    }
}