import java.util.Scanner;

    public class Ejercicio2 {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);


            System.out.print("Ingresar la edad de Pepito: ");
            int edadPepito = sc.nextInt();

            System.out.print("Ingresar la edad de Sebastian: ");
            int edadJuan = sc.nextInt();


            System.out.println("¿Pepito es mayor que Juan? " + (edadPepito > edadJuan));
            System.out.println("¿Pepito es menor que Juan? " + (edadPepito < edadJuan));
            System.out.println("¿Pepito tiene la misma edad que Juan? " + (edadPepito == edadJuan));

            sc.close();
        }
    }

