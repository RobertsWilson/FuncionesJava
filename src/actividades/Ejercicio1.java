package actividades;

import java.util.Scanner;
import java.util.logging.Logger;

public class Ejercicio1 {
    public static final Logger log =
            Logger.getLogger(Ejercicio1.class.getName());

    public static void main(String[] args) {
    /* Crear un programa que permita ingresar las notas de  estudiantes y calcule:
    El promedio de notas.
    La nota más alta.
    La nota más baja.
    Cantidad de aprobados (nota ≥ 6).
    Usar un array para almacenar las notas.
    Funciones para cada cálculo (calcularPromedio(), encontrarMaxima(), etc.).
    Validar que las notas estén entre 0 y 10
     */

        int cantidadAlumnos = ingresarNro("la cantidad de Alumnos");
        int cantidadNotas = ingresarNro("la cantidad de Notas");

        int[] notas = new int[cantidadNotas];
        ingresarNotas(notas);
        mostrarNotas(notas);

        log.info("La mayor nota es: " + encontrarMayor(notas));
        log.info("La menor nota es: " + encontrarMenor(notas));
        log.info("La cantidad de alumnos aprobados es: " + encontrarAprobados(notas));
        log.info("El promedio de notas es: " + calcularPromedio(notas));
    }

    public static int ingresarNro(String mensaje) {
        Scanner sc = new Scanner(System.in);
        log.info("Ingrese " + mensaje);

        return sc.nextInt();
    }

    public static void ingresarNotas(int[] notas) {
        for (int i = 0; i < notas.length; i++) {
            do {
                notas[i] = ingresarNro("ingrese la calificacion de la nota " + (i + 1) + " entre 0 y 10.");
            } while (notas[i] < 0 || notas[i] > 10);

        }
    }

    public static void mostrarNotas(int[] notas) {
        for (int i = 0; i < notas.length; i++) {
            log.info("La nota " + (i + 1) + " es " + notas[i]);
        }
    }

    public static int encontrarMayor(int[] notas) {
        int mayor = 0;
        for (int i = 0; i < notas.length; i++) {
            mayor = (notas[i] > mayor) ? notas[i] : mayor;
        }
        return mayor;
    }

    public static int encontrarMenor(int[] notas) {
        int menor = notas[0];
        for (int i = 0; i < notas.length; i++) {
            menor = (notas[i] < menor) ? notas[i] : menor;

        }
        return menor;
    }

    public static int calcularPromedio(int[] notas) {
        int promedio = 0;
        for (int i = 0; i < notas.length; i++) {
            promedio = promedio + notas[i];

        }
        promedio = promedio / notas.length;
        return promedio;
    }

    public static int encontrarAprobados(int[] notas) {
        int aprobados = 0;
        for (int i = 0; i < notas.length; i++) {
            if (notas[i] >= 6) {
                aprobados++;
            }
        }
        return aprobados;
    }

}