import java.util.Scanner;

public class InfPersonal3 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.println("¿Cuál es el nombre de la 1ºpersona?");
        String nombre1 = teclado.nextLine();
        System.out.println("¿Cuál es el email de la 1ºpersona?");
        String email1 = teclado.nextLine();
        System.out.println("¿Cuántos años tiene la 1ºpersona?");
        int edad1 = teclado.nextInt();
        teclado.nextLine();

        System.out.println("¿Cuál es el nombre de la 2ºpersona?");
        String nombre2 = teclado.nextLine();
        System.out.println("¿Cuál es el email de la 2ºpersona?");
        String email2 = teclado.nextLine();
        System.out.println("¿Cuántos años tiene la 2ºpersona?");
        int edad2 = teclado.nextInt();
        teclado.nextLine();

        System.out.println("¿Cuál es el nombre de la 3ºpersona?");
        String nombre3 = teclado.nextLine();
        System.out.println("¿Cuál es el email de la 3ºpersona?");
        String email3 = teclado.nextLine();
        System.out.println("¿Cuántos años tiene la 3ºpersona?");
        int edad3 = teclado.nextInt();

        System.out.println("La 1ºpersona se llama " + nombre1 + ", puedes contactarle en "
                + email1 + " y tiene " + edad1 + " años.");
        System.out.println("La 2ºpersona se llama " + nombre2 + ", puedes contactarle en "
                + email2 + " y tiene " + edad2 + " años.");
        System.out.println("La 3ºpersona se llama " + nombre3 + ", puedes contactarle en "
                + email3 + " y tiene " + edad3 + " años.");


        /*
        for (int i = 1; i < 4; i++) {
            System.out.println("¿Cuál es el nombre de la " + i + "ºpersona?");
            String nombre = teclado.nextLine();
            System.out.println("¿Cuál es el email de la " + i + "ºpersona?");
            String email = teclado.nextLine();
            System.out.println("¿Cuántos años tiene la " + i + "ºpersona?");
            int edad = teclado.nextInt();
            teclado.nextLine();

            System.out.println("La " + i + "ºpersona se llama " + nombre + ", puedes contactarle en "
                + email + " y tiene " + edad + " años.");
        }
        */
    }
}
