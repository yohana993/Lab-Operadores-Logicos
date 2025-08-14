package Ejercicio2;
import java.util.Scanner;

public class Edad {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingresa un primer nombre: ");
        String nombre1 = scanner.nextLine();

        System.out.print("Ingresa su edad: ");
        int edad1 = scanner.nextInt();
        scanner.nextLine(); // Limpiar buffer

        System.out.print("Ingresa un segundo nombre: ");
        String nombre2 = scanner.nextLine();

        System.out.print("Ingresa su edad: ");
        int edad2 = scanner.nextInt();

        if (edad1 == edad2) {
            System.out.println(nombre1 + " y " + nombre2 + " tienen la misma edad");
        } else if (edad1 < edad2) {
            System.out.println(nombre1 + " es menor que " + nombre2);
        } else if (edad1 > edad2) {
            System.out.println(nombre1 + " es mayor que " + nombre2);
        } else {
            System.out.println("Error en la toma de datos");
        }

        scanner.close();
    }
}
