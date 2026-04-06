public class Main {
    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE INVENTARIO ===\n");

        InventoryManager inventario = new InventoryManager();

        try {
            // Cargar catálogo inicial
            Product laptop = new Product(1L, "Laptop Dell XPS", 45999.99, 10);
            laptop.setCategoria("Electrónica");
            laptop.setDescripcion("Laptop Dell XPS 13 con procesador Intel i7");

            Product mouse = new Product(2L, "Mouse Logitech MX", 599.99, 50);
            mouse.setCategoria("Accesorios");
            mouse.setDescripcion("Mouse inalámbrico Logitech MX Master");

            Product monitor = new Product(3L, "Monitor LG 27'", 8999.99, 15);
            monitor.setCategoria("Electrónica");
            monitor.setDescripcion("Monitor LG UltraWide 27 pulgadas");

            Product teclado = new Product(4L, "Teclado Mecánico", 1899.99, 25);
            teclado.setCategoria("Accesorios");
            teclado.setDescripcion("Teclado mecánico RGB");

            Product audifonos = new Product(5L, "Audífonos Sony", 2999.99, 0);
            audifonos.setCategoria("Audio");
            audifonos.setDescripcion("Audífonos Sony WH-1000XM4");

            // Agregar productos al inventario
            inventario.agregarProducto(laptop);
            inventario.agregarProducto(mouse);
            inventario.agregarProducto(monitor);
            inventario.agregarProducto(teclado);
            inventario.agregarProducto(audifonos);

            // Mostrar estadísticas
            System.out.println("=== INVENTARIO INICIAL ===");
            System.out.printf("Valor total del inventario: $%.2f%n", inventario.calcularValorInventario());
            System.out.println("Productos sin stock: " + inventario.contarConStockBajo(1));
            System.out.println("Total de productos: " + inventario.getCantidadProductos());

            System.out.println("\n=== SIMULANDO VENTAS ===");

            // Simular ventas
            Product laptopVenta = inventario.buscarPorNombre("Laptop Dell XPS");
            if (laptopVenta != null && laptopVenta.puedeVender(3)) {
                boolean exitoVenta = laptopVenta.reducirStock(3);
                if (exitoVenta) {
                    System.out.println("✅ Venta: 3x Laptop → Stock restante: " + laptopVenta.getStock());
                }
            }

            // Agregar stock
            Product audifonosRepo = inventario.buscarPorNombre("Audífonos Sony");
            if (audifonosRepo != null) {
                audifonosRepo.agregarStock(20);
                System.out.println("📦 Reposición: 20x Audífonos → Stock: " + audifonosRepo.getStock());
            }

            // Intentar vender mouse
            Product mouseVenta = inventario.buscarPorNombre("Mouse Logitech MX");
            if (mouseVenta != null && mouseVenta.puedeVender(5)) {
                boolean exitoVenta = mouseVenta.reducirStock(5);
                if (exitoVenta) {
                    System.out.println("✅ Venta: 5x Mouse → Stock restante: " + mouseVenta.getStock());
                }
            }

            // Listar productos activos
            System.out.println("\n=== PRODUCTOS ACTIVOS ===");
            Product[] activos = inventario.listarActivos();
            for (Product p : activos) {
                System.out.printf(" %-25s $%8.2f Stock: %3d %s%n",
                        p.getNombre(),
                        p.getPrecio(),
                        p.getStock(),
                        p.tieneStock() ? "✅" : "❌");
            }

            // Estadísticas finales
            System.out.println("\n=== ESTADÍSTICAS FINALES ===");
            System.out.printf("Valor total actual: $%.2f%n", inventario.calcularValorInventario());
            System.out.println("Productos con stock bajo (< 10): " + inventario.contarConStockBajo(10));
            System.out.println("Productos sin stock: " + inventario.contarConStockBajo(1));

        } catch (Exception e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }
}