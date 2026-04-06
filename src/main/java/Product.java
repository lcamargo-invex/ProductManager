public class Product {
    // Campos privados
    private Long id;
    private String nombre;
    private String descripcion;
    private Double precio;
    private Integer stock;
    private String categoria;
    private Boolean activo;

    // Constructor vacío
    public Product() {
        this.activo = true; // valor por defecto
    }

    // Constructor con todos los campos obligatorios
    public Product(long id, String nombre, double precio, int stock) {
        this(); // Llama al constructor por defecto primero
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }

    // ── MÉTODOS DE COMPORTAMIENTO ──────

    // Lógica de negocio encapsulada en el objeto
    public boolean tieneStock() {
        return this.stock > 0;
    }
    public boolean puedeVender(int cantidad) {
        return this.activo && this.stock >= cantidad;
    }
    public boolean reducirStock(int cantidad) {
        if (puedeVender(cantidad)) {
            this.stock -= cantidad;
            return true;
        }
        return false;
    }

    public void agregarStock(int cantidad) {
        if (cantidad > 0) {
            this.stock = (this.stock == null) ? cantidad : this.stock + cantidad;
        }
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Double getPrecio() {
        return precio;
    }

    public void setPrecio(Double precio) {
        this.precio = precio;
    }

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public Boolean getActivo() {
        return activo;
    }

    public void setActivo(Boolean activo) {
        this.activo = activo;
    }

    // ── toString — Representación textual ────────────────────────────
    @Override
    public String toString() {
        return "Product{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", descripcion='" + descripcion + '\'' +
                ", precio=" + precio +
                ", stock=" + stock +
                ", categoria='" + categoria + '\'' +
                ", activo=" + activo +
                '}';
    }
}
