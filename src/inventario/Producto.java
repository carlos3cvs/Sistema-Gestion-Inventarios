package inventario;

/**
 * Clase abstracta que representa un producto genérico
 * dentro del sistema de gestión de inventarios.
 *
 * Esta clase contiene atributos y métodos comunes
 * para todos los tipos de productos.
 */
public abstract class Producto implements Gestionable {

    // Atributos comunes para todos los productos.
    private int id;
    private String nombre;
    private double precio;
    private int stock;

    /**
     * Constructor de la clase Producto.
     *
     * @param id identificador único del producto
     * @param nombre nombre del producto
     * @param precio precio del producto
     * @param stock cantidad disponible
     */
    public Producto(int id, String nombre, double precio, int stock) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }

    // Getters

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public int getStock() {
        return stock;
    }

    // Setters

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    /**
     * Actualiza la cantidad de productos disponibles.
     *
     * @param cantidad nueva cantidad de stock
     */
    @Override
    public void actualizarStock(int cantidad) {
        this.stock = cantidad;
    }

    /**
     * Método abstracto que obliga a las clases derivadas
     * a implementar su propia descripción.
     *
     * Aquí aplicaremos polimorfismo.
     */
    public abstract String obtenerCategoria();

    /**
     * Método abstracto que permite calcular
     * información específica de cada tipo de producto.
     */
    public abstract double calcularValorInventario();
}