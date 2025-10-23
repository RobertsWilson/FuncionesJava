package actividades;

import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;
import java.util.logging.Logger;

public class Ejercicio2 {
    public static final Logger log=
            Logger.getLogger(Ejercicio2.class.getName());

    public static void main(String[] args) {
    /* Generar un array con números aleatorios (entre 1 y 100) y permitir al usuario buscar un número en él.
    Función para generar el array con números aleatorios (generarArray()).
    Función para buscar un número y devolver su posición (buscarNumero()).
    Función para ordenar el array (ordenarArray()).
    Función para mostrar el array (mostrarArray()).
     */
        int[] nroGenerados=new int[5];
        generarNumerosArray(nroGenerados);

        Scanner sc= new Scanner(System.in);
        log.info("Ingrese el numero que desea buscar:");
        int usuario = sc.nextInt();

        int posicion = buscarNumero(nroGenerados, usuario);

        //condicional para identificar si el numero esta en el array o no
        if (posicion != -1) {
            log.info("El número buscado está en la posición: " + posicion);
        } else {
            log.info("El número no se encuentra en el array.");
        }

        ordenarArray(nroGenerados);
        mostrarNumerosArray(nroGenerados);
    }

    //funcion para generar los numeros aleatorios del array
    public static void generarNumerosArray(int[] nroGenerados){
        Random random=new Random();
        for (int i=0;i< nroGenerados.length;i++){
            nroGenerados[i]= random.nextInt(100)+1;
        }
    }

    //funcion para buscar el numero que ingresa el usuario
    public static int buscarNumero(int[] nroGenerados, int usuario) {
        for (int i = 0; i < nroGenerados.length; i++) {
            if (usuario == nroGenerados[i]) {
                return i;
            }
        }
        //retornamos -1 ya que es un valor que no va a estar en el array
        return -1;
    }

    //Funcion para mostrar los numeros en el array.
    public static void mostrarNumerosArray(int[] nroGenerados){
        for (int i = 0; i < nroGenerados.length; i++) {
            log.info("El numero generado en la posicion " + (i + 1) + " es " + nroGenerados[i]);
        }
    }

    //funcion para ordenar los numeros del array de menor a mayor.
    public static void ordenarArray(int[] nroGenerados){
        Arrays.sort(nroGenerados);
    }
}