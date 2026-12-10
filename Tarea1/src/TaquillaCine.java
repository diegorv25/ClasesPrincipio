import java.util.Scanner;

public class TaquillaCine {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        double precioBase = 8.50;

        System.out.println("¿Cuál es el título de la película?");
        String titulo = teclado.nextLine();

        System.out.println("¿Cuántas entradas deseas comprar? (en números enteros)");
        int entradas = teclado.nextInt();
        System.out.println("¿Cuántos años tiene el comprador? (en números enteros)");
        int edad = teclado.nextInt();
        teclado.nextLine();

        System.out.println("¿Posee carnet de estudiante? (true/false)");
        boolean carnet = teclado.nextBoolean();

        double subtotal = (double) entradas * precioBase;
        int descuento;

        if (edad < 12){
            descuento = 50;
        } else if (edad < 25 && carnet){
            descuento = 20;
        } else {
            descuento = 0;
        }

        double totalAPagar = (double) subtotal - (descuento * subtotal)/100;

        System.out.println("La película es " + titulo + ", se han comprado un total de " + entradas +
                " entradas\nSubtotal: " + subtotal + "€\nDescuento aplicado: " + descuento +
                "%\nTotal a pagar: " + totalAPagar + "€");
    }
}
