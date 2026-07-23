package inventario;

/**
 * Interfaz que define las operaciones básicas
 * que pueden realizar los productos del inventario.
 */
public interface Gestionable {

    /**
     * Muestra la información del producto.
     */
    void mostrarInformacion();

    /**
     * Actualiza la cantidad disponible del producto.
     *
     * @param cantidad nueva cantidad disponible
     */
    void actualizarStock(int cantidad);
}