import java.util.Scanner;

public class PrestamoBancario {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.println("¿Cuál es el nombre del solicitante del préstamo?");
        String nombre = teclado.nextLine();

        System.out.println("¿Cuántos años tiene el solicitante? (en números enteros)");
        int edad = teclado.nextInt();
        teclado.nextLine();

        System.out.println("¿Cuáles son los ingresos mensuales netos del solicitante? (en euros y números decimales)");
        double ingresosMensuales = teclado.nextDouble();
        teclado.nextLine();

        System.out.println("¿Cuál es la cantidad total solicitada del préstamo? (en euros y números decimales)");
        double cantidadSolicitada = teclado.nextDouble();
        teclado.nextLine();

        System.out.println("¿Cuántos meses tardaría en devolverlo el solicitante? (en números enteros)");
        int meses = teclado.nextInt();
        teclado.nextLine();

        System.out.println("¿El solicitante tiene deudas impagadas actualmente? (true/false)");
        boolean deudasImpagadas = teclado.nextBoolean();

        double cuotaMensual = (double) cantidadSolicitada/meses;
        double limiteMaximo = ingresosMensuales * 0.35;

        if (edad >= 21 && !deudasImpagadas){
            if (cuotaMensual <= limiteMaximo){
                System.out.println("El crédito ha sido APROBADO\nCuota mensual resultante: " + cuotaMensual +
                        "\nCuota máxima permitida: " + limiteMaximo);
            } else {
                System.out.println("El crédito ha sido DENEGADO\nCuota mensual resultante: " + cuotaMensual +
                        "\nCuota máxima permitida: " + limiteMaximo);
            }
        } else {
            System.out.println("El crédito ha sido DENEGADO\nNo se cumplen los requisitos " +
                    "de edad o/y no se cumple la ausencia de deudas");
        }
    }
}
