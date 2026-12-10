import java.util.Scanner;

public class Principal {
    //linea para hacer el programa ejecutable
    public static void main(String[] args) {
        //para imprimir en pantalla
        //System.out.println es el comando para escribir en pantalla
        //() contiene el texto
        //El texto debe ir entre comillas dobles
        System.out.println("Hello world");

        //Para meter datos en el programa
        //Scanner teclado = new Scanner(System.in);
        //a partir de escribir esto, podemos escribir teclado.nextLine() para leer datos
        Scanner teclado = new Scanner(System.in);
        System.out.println("¿Cómo te llamas?");
        String nombre = teclado.nextLine();

        System.out.println("¿Qué edad tienes?");
        //Si queremos introducir un número entero, usamos nextInt()
        int edad = teclado.nextInt();

        System.out.println("Hola " + nombre + " ya sabía que tenías " + edad + " años");

        System.out.println("Vamos a calcular el área de una circunferencia");
        System.out.println("¿Qué radio tiene la circunferencia?");
        int radio = teclado.nextInt();
        System.out.println("Ok, el radio es de: " + radio);
        System.out.println("Vamos a calcular el área de una circunferencia");
        double area = 3.14 * radio * radio;
        System.out.println("El área de la circunferencia es: " + area);


    }
}
