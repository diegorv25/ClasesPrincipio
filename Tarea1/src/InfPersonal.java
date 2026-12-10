import java.util.Scanner;

public class InfPersonal {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.println("¿Cuál es tu nombre?");
        String nombre = teclado.nextLine();

        System.out.println("¿Cuál es tu dirección?");
        String direccion = teclado.nextLine();

        System.out.println("¿Cuál es tu email?");
        String email = teclado.nextLine();

        System.out.println("¿Cuántos años tienes?");
        int edad = teclado.nextInt();

        System.out.println("Soy " + nombre + ", vivo en " + direccion
                + ", puedes contactarme en " + email + " y tengo " + edad + " años.");
    }
}
