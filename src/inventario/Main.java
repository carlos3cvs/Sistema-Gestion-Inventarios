package inventario;

import java.util.ArrayList;

/**
 * Clase principal del sistema de gestión de inventarios.
 *
 * En esta clase se demuestra el uso del polimorfismo
 * mediante una lista de objetos de tipo Producto.
 */
public class Main {

    public static void main(String[] args) {

        // ==========================================
        // 1. CREACIÓN DEL INVENTARIO
        // ==========================================

        // Creamos una lista de tipo Producto.
        // Esta lista puede almacenar diferentes clases
        // que heredan de Producto.
        ArrayList<Producto> inventario = new ArrayList<>();


        // ==========================================
        // 2. AGREGAR PRODUCTOS
        // ==========================================

        // Agregamos un producto electrónico.
        inventario.add(
                new Electronico(
                        1,
                        "Laptop Lenovo",
                        15000.00,
                        5,
                        24
                )
        );

        // Agregamos un alimento.
        inventario.add(
                new Alimento(
                        2,
                        "Café",
                        150.00,
                        20,
                        "30/12/2026"
                )
        );

        // Agregamos una prenda de ropa.
        inventario.add(
                new Ropa(
                        3,
                        "Playera",
                        350.00,
                        10,
                        "M",
                        "Algodón"
                )
        );


        // ==========================================
        // 3. MOSTRAR INVENTARIO INICIAL
        // ==========================================

        System.out.println("==========================================");
        System.out.println("     SISTEMA DE GESTIÓN DE INVENTARIOS");
        System.out.println("==========================================");

        System.out.println();
        System.out.println("           INVENTARIO INICIAL");
        System.out.println("------------------------------------------");

        // Recorremos la lista utilizando polimorfismo.
        // Cada objeto ejecutará su propia versión
        // del método mostrarInformacion().
        for (Producto item : inventario) {

            System.out.println();

            item.mostrarInformacion();

            System.out.println("------------------------------------------");
        }


        // ==========================================
        // 4. CALCULAR VALOR TOTAL INICIAL
        // ==========================================

        double valorTotalInicial = 0;

        for (Producto item : inventario) {

            valorTotalInicial +=
                    item.calcularValorInventario();
        }

        System.out.println();
        System.out.println("==========================================");
        System.out.println("       VALOR TOTAL DEL INVENTARIO");
        System.out.println("==========================================");

        System.out.println(
                "Valor total inicial: $" +
                        valorTotalInicial
        );


        // ==========================================
        // 5. ACTUALIZAR STOCK
        // ==========================================

        System.out.println();
        System.out.println("==========================================");
        System.out.println("       ACTUALIZACIÓN DE INVENTARIO");
        System.out.println("==========================================");

        // Obtenemos el primer producto de la lista.
        // En este caso, es la Laptop Lenovo.
        Producto productoSeleccionado =
                inventario.get(0);

        System.out.println(
                "Producto seleccionado: " +
                        productoSeleccionado.getNombre()
        );

        System.out.println(
                "Stock anterior: " +
                        productoSeleccionado.getStock()
        );

        // Actualizamos el stock de 5 a 8 unidades.
        productoSeleccionado.actualizarStock(8);

        System.out.println(
                "Stock actualizado: " +
                        productoSeleccionado.getStock()
        );


        // ==========================================
        // 6. CALCULAR NUEVO VALOR DEL INVENTARIO
        // ==========================================

        double nuevoValorTotal = 0;

        for (Producto item : inventario) {

            nuevoValorTotal +=
                    item.calcularValorInventario();
        }

        System.out.println();
        System.out.println("==========================================");
        System.out.println("      VALOR ACTUALIZADO DEL INVENTARIO");
        System.out.println("==========================================");

        System.out.println(
                "Nuevo valor total: $" +
                        nuevoValorTotal
        );


        // ==========================================
        // 7. FIN DEL PROGRAMA
        // ==========================================

        System.out.println();
        System.out.println("==========================================");
        System.out.println("    PROCESO FINALIZADO CORRECTAMENTE");
        System.out.println("==========================================");
    }
}