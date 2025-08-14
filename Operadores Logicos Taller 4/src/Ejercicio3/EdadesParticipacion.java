package Ejercicio3;
import java.util.Scanner;
public class EdadesParticipacion {
    public static void main(String[] args){
    Scanner scanner = new Scanner(System.in);
    System.out.print("Ingresa la edad del primer participante: ");
    int participante1 = scanner.nextInt();
        scanner.nextLine(); // Limpia el buffer
    System.out.print("Ingresa la edad del segundo participante: ");
    int participante2 = scanner.nextInt();
        scanner.nextLine(); // Limpia el buffer

    if (participante1 >= 18 && participante2 >=18){
        System.out.println("Ambos participantes tienen mas de 18 años.");
    }
    else if (participante1 <18 && participante2 <18){
        System.out.println("Participantes menores de edad.");
    }
    else if (participante1 <=30 && participante2 <=30){
        System.out.println("Participantes menores de 30 años.");
    }
    else if (participante1 >50 && participante2 >50){
        System.out.println("Participantes mayores de 50 años.");
    }

    scanner.close();
}}
