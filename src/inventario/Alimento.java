package inventario;

/**
 * Clase derivada que representa productos alimenticios.
 *
 * Hereda de Producto y agrega la fecha de caducidad.
 */
public class Alimento extends Producto {

    private String fechaCaducidad;

    /**
     * Constructor de la clase Alimento.
     */
    public Alimento(int id, String nombre, double precio,
                    int stock, String fechaCaducidad) {

        super(id, nombre, precio, stock);
        this.fechaCaducidad = fechaCaducidad;
    }

    /**
     * Obtiene la fecha de caducidad.
     *
     * @return fecha de caducidad
     */
    public String getFechaCaducidad() {
        return fechaCaducidad;
    }

    /**
     * Implementación específica del método abstracto.
     */
    @Override
    public String obtenerCategoria() {
        return "Alimento";
    }

    /**
     * Calcula el valor total del inventario.
     */
    @Override
    public double calcularValorInventario() {
        return getPrecio() * getStock();
    }

    /**
     * Muestra la información del alimento.
     */
    @Override
    public void mostrarInformacion() {
        System.out.println("ID: " + getId());
        System.out.println("Producto: " + getNombre());
        System.out.println("Categoría: " + obtenerCategoria());
        System.out.println("Precio: $" + getPrecio());
        System.out.println("Stock: " + getStock());
        System.out.println("Fecha de caducidad: " +
                fechaCaducidad);
        System.out.println("Valor del inventario: $" +
                calcularValorInventario());
    }
}