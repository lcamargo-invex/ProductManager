public class InventoryManager {
    private Product[] productos;
    private int cantidadProductos;
    private static final int TAMAÑO_MAXIMO = 100;

    // Constructor
    public InventoryManager() {
        this.productos = new Product[TAMAÑO_MAXIMO];
        this.cantidadProductos = 0;
    }

    // Paso 8: Agregar producto con validaciones
    public void agregarProducto(Product producto) throws Exception {
        // Validar que el array no esté lleno
        if (cantidadProductos >= TAMAÑO_MAXIMO) {
            throw new Exception("El inventario está lleno. Capacidad máxima: " + TAMAÑO_MAXIMO);
        }

        // Validar duplicados por nombre
        for (int i = 0; i < cantidadProductos; i++) {
            if (productos[i].getNombre().equalsIgnoreCase(producto.getNombre())) {
                throw new Exception("Ya existe un producto con el nombre: " + producto.getNombre());
            }
        }

        // Agregar el producto
        productos[cantidadProductos] = producto;
        cantidadProductos++;
    }

    // Paso 9: Buscar producto por nombre
    public Product buscarPorNombre(String nombre) {
        for (int i = 0; i < cantidadProductos; i++) {
            if (productos[i].getNombre().equalsIgnoreCase(nombre)) {
                return productos[i];
            }
        }
        return null; // No se encontró
    }

    // Paso 10: Listar solo productos activos
    public Product[] listarActivos() {
        // Contar productos activos primero
        int countActivos = 0;
        for (int i = 0; i < cantidadProductos; i++) {
            if (productos[i].getActivo()) {
                countActivos++;
            }
        }

        // Crear array del tamaño exacto
        Product[] productosActivos = new Product[countActivos];
        int index = 0;

        // Llenar el array con productos activos
        for (int i = 0; i < cantidadProductos; i++) {
            if (productos[i].getActivo()) {
                productosActivos[index] = productos[i];
                index++;
            }
        }

        return productosActivos;
    }

    // Paso 11: Calcular valor total del inventario
    public double calcularValorInventario() {
        double valorTotal = 0.0;

        for (int i = 0; i < cantidadProductos; i++) {
            Product producto = productos[i];
            if (producto.getActivo()) {
                valorTotal += producto.getPrecio() * producto.getStock();
            }
        }

        return valorTotal;
    }

    // Paso 12: Contar productos con stock bajo
    public int contarConStockBajo(int umbral) {
        int contador = 0;

        for (int i = 0; i < cantidadProductos; i++) {
            if (productos[i].getStock() < umbral) {
                contador++;
            }
        }

        return contador;
    }

    public int getCantidadProductos() {
        return cantidadProductos;
    }
}
