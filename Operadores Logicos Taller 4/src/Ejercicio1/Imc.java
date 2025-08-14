package Ejercicio1;
import java.util.Scanner;

public class Imc {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingresa tu Peso en KG: ");
        double peso = scanner.nextDouble();

        System.out.print("Ingresa tu Estatura en CM: ");
        double estatura = scanner.nextDouble();

        // Convertir estatura de cm a metros
        estatura = estatura / 100;

        // Calcular IMC
        double resultado = peso / (estatura * estatura);

        int resultado2 = (int) resultado;

        System.out.println("Tu IMC es de: " + resultado + " y el entero más cercano es: " + resultado2);

        scanner.close();
    }
}

