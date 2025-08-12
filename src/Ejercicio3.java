import java.util.Scanner;

public class Ejercicio3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese la edad de la primera persona: ");
        int edad1 = sc.nextInt();

        System.out.print("Ingrese la edad de la segunda persona: ");
        int edad2 = sc.nextInt();

        boolean mayores18 = (edad1 > 18) && (edad2 > 18);
        boolean menores30 = (edad1 < 30) && (edad2 < 30);
        boolean algunoMayor50 = (edad1 > 50) || (edad2 > 50);

        System.out.println("¿Ambos son mayores de 18 años? " + mayores18);
        System.out.println("¿Ambos son menores de 30 años? " + menores30);
        System.out.println("¿Alguno es mayor de 50 años? " + algunoMayor50);

        sc.close();
    }
}
