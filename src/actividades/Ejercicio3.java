package actividades;

import java.util.Scanner;
import java.util.logging.Logger;

public class Ejercicio3 {
    public static final Logger log =
            Logger.getLogger(Ejercicio3.class.getName());

    public static void main(String[] args) {
    /*Simular un inventario de productos (usar un array para nombresProd y otro para cantidades). Funciones para:
    agregarProducto() (nombre y cantidad).
    buscarProducto() (por nombre).
    actualizarStock() (incrementar/disminuir).
    mostrarInventario().
    Validar que no se repitan productos (usar condicionales).*/
        String[] nombresProd = new String[2];
        int[] cantidades = new int[2];
        agregarProductos(nombresProd, cantidades);
        buscarProductos(nombresProd);
        mostrarInventario(nombresProd, cantidades);
        actualizarStock(nombresProd, cantidades);
        mostrarInventario(nombresProd, cantidades);
    }

    //funcion para agregar los productos con nombres y cantidades
    public static void agregarProductos(String[] nombresProd, int[] cantidades) {
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < nombresProd.length; i++) {
            log.info("Ingrese el nombre del producto: ");
            String nombre = sc.nextLine();

            //llamamos a la funcion en donde buscamos en el array un elemento registrado
            if (productoYaRegistrado(nombresProd, nombre)) {
                log.info("El producto ya esta registrado");
                i--;
                continue;
            }

            nombresProd[i] = nombre;

            log.info("Ingrese las cantidades del producto: ");
            cantidades[i] = sc.nextInt();
            sc.nextLine();
        }
    }

    //funcion para buscar un producto en espeficico y saber si se encuentra en el stock
    public static void buscarProductos(String[] nombresProd) {
        Scanner sc = new Scanner(System.in);
        log.info("Ingrese el nombre del producto a buscar:");
        String productobus = sc.nextLine();

        boolean registrado = false;
        for (String nombre : nombresProd) {
            if (productobus.equalsIgnoreCase(nombre)) {
                log.info("El producto: " + productobus + " se encuentra en stock.");
                registrado = true;
                break;
            }
        }

        if (!registrado) {
            log.info("El producto: " + productobus + " no se encuentra en stock.");
        }
    }

    //funcion para identificar si un producto ya esta registrado o no
    public static boolean productoYaRegistrado(String[] nombresProd, String nombre) {
        for (String prod : nombresProd) {
            if (nombre.equalsIgnoreCase(prod)) {
                return true;
            }
        }
        return false;
    }

    public static void mostrarInventario(String[] nombresProd, int[] cantidades) {
        for (int i = 0; i < nombresProd.length; i++) {
            log.info("Producto: " + nombresProd[i] + " | Cantidad: " + cantidades[i]);
        }
    }

    public static void actualizarStock(String[] nombresProd, int[] cantidades) {
        Scanner sc = new Scanner(System.in);
        log.info("Ingrese el nombre del producto que desea actualizar:");
        String productoLista = sc.nextLine();

        boolean encontrado = false;
        for (int i = 0; i < nombresProd.length; i++) {
            if (productoLista.equalsIgnoreCase(nombresProd[i])) {
                log.info("Producto encontrado: " + nombresProd[i] + " Stock actual: " + cantidades[i]);
                log.info("Ingrese la nueva cantidad:");
                int nuevaCantidad = sc.nextInt();
                cantidades[i] = nuevaCantidad;
                log.info("Se actualizo el stock.");
                encontrado = true;
                break;
            }
        }

        if (!encontrado) {
            log.info("El producto no fue encontrado en el inventario.");
        }
    }
}