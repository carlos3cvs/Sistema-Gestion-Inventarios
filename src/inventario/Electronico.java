package inventario;

/**
 * Clase derivada que representa productos electrónicos.
 *
 * Hereda los atributos y métodos de la clase Producto
 * y agrega características específicas de los electrónicos.
 */
public class Electronico extends Producto {

    private int garantiaMeses;

    /**
     * Constructor de la clase Electronico.
     *
     * @param id identificador del producto
     * @param nombre nombre del producto
     * @param precio precio del producto
     * @param stock cantidad disponible
     * @param garantiaMeses duración de la garantía en meses
     */
    public Electronico(int id, String nombre, double precio,
                       int stock, int garantiaMeses) {

        super(id, nombre, precio, stock);
        this.garantiaMeses = garantiaMeses;
    }

    /**
     * Obtiene la duración de la garantía.
     *
     * @return garantía en meses
     */
    public int getGarantiaMeses() {
        return garantiaMeses;
    }

    /**
     * Implementación específica del método abstracto.
     */
    @Override
    public String obtenerCategoria() {
        return "Electrónico";
    }

    /**
     * Calcula el valor total del inventario
     * para este producto electrónico.
     */
    @Override
    public double calcularValorInventario() {
        return getPrecio() * getStock();
    }

    /**
     * Muestra información específica del producto electrónico.
     */
    @Override
    public void mostrarInformacion() {
        System.out.println("ID: " + getId());
        System.out.println("Producto: " + getNombre());
        System.out.println("Categoría: " + obtenerCategoria());
        System.out.println("Precio: $" + getPrecio());
        System.out.println("Stock: " + getStock());
        System.out.println("Garantía: " + garantiaMeses + " meses");
        System.out.println("Valor del inventario: $" +
                calcularValorInventario());
    }
}