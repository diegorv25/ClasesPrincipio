import java.util.Scanner;

public class Triangulo {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.println("¿Cuánto mide la altura del triángulo? (en cm y con números enteros)");
        int altura = teclado.nextInt();

        System.out.println("¿Cuánto mide la base del triángulo? (en cm y con números enteros)");
        int base = teclado.nextInt();

        double area = (double) base * altura / 2;
        System.out.println("El área del triángulo es de : " + area + " metros cuadrados");


        /*
        En caso de que se pidan números decimales sería así:

        System.out.println("¿Cuánto mide la altura del triángulo? (en cm y con números decimales)");
        double altura = teclado.nextDouble();

        System.out.println("¿Cuánto mide la base del triángulo? (en cm y con números decimales)");
        double base = teclado.nextDouble();

        double area = base * altura / 2;
        System.out.println("El área del triángulo es de : " + area + " metros cuadrados");

        Esta última parte también se podría hacer así:
        System.out.println("El área del triángulo es de : " + base * altura / 2 + " metros cuadrados");
        */
    }
}
