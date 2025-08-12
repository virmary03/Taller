import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese su peso en kg: ");
        double peso = sc.nextDouble();

        System.out.print("Ingrese su altura en metros: ");
        double altura = sc.nextDouble();

        double imc = peso / (altura * altura);
        int imcEntero = (int) imc;

        System.out.println("IMC exacto: " + imc);
        System.out.println("IMC entero: " + imcEntero);

        sc.close();
    }
}
