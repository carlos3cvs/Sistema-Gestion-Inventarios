package inventario;

/**
 * Clase derivada que representa productos de ropa.
 *
 * Hereda las características comunes de Producto
 * y agrega información específica como talla y material.
 */
public class Ropa extends Producto {

    private String talla;
    private String material;

    /**
     * Constructor de la clase Ropa.
     */
    public Ropa(int id, String nombre, double precio,
                int stock, String talla, String material) {

        super(id, nombre, precio, stock);
        this.talla = talla;
        this.material = material;
    }

    /**
     * Implementación específica del método abstracto.
     */
    @Override
    public String obtenerCategoria() {
        return "Ropa";
    }

    /**
     * Calcula el valor total del inventario.
     */
    @Override
    public double calcularValorInventario() {
        return getPrecio() * getStock();
    }

    /**
     * Muestra la información de la prenda.
     */
    @Override
    public void mostrarInformacion() {
        System.out.println("ID: " + getId());
        System.out.println("Producto: " + getNombre());
        System.out.println("Categoría: " + obtenerCategoria());
        System.out.println("Precio: $" + getPrecio());
        System.out.println("Stock: " + getStock());
        System.out.println("Talla: " + talla);
        System.out.println("Material: " + material);
        System.out.println("Valor del inventario: $" +
                calcularValorInventario());
    }
}