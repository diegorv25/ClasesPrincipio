import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {

        //TIPO DE DATO  - nombreVariable = valor o dato;
        //cadena de texto
        String nombre = "Juan";
        //valor numérico entero (sin decimales)
        int edad = 20;
        //String edad2 = "20 años"; texto entre comillas y color verde
        //valor numérico con decimales (se pone PUNTO)
        double peso = 70.5;
        //valores lógicos (true o false)
        boolean esMayorDeEdad = true;

        //PARA MOSTRAR INFORMACIÓN EN LA CONSOLA
        System.out.println("CADENA DE TEXTO");
        //PARA MOSTRAR VALORES DE VARIABLE EN LA CONSOLA
        System.out.println(nombre);
        //PARA MOSTRAR VALORES DE VARIABLE EN LA CONSOLA Y CADENAS DE TEXTO
        //En estos casos hay que concatenar las cadenas de texto, usamos el signo +
        System.out.println("Mi nombre es " + nombre);
        System.out.println("Mi nombre es " + nombre + " y tengo " + edad + " años");
        System.out.println(nombre + " " + edad);

        //PARA SOLICITAR DATOS AL USUARIO MEDIANTE CONSOLA
        //Necesitamos decirle que tenemos que leer del teclado
        Scanner teclado = new Scanner(System.in);
        //Primero mandamos mensaje pidiendo el dato
        System.out.println("¿A qué te dedicas?");
        //Recogemos lo que escribe el usuario por teclado
        String profesion = teclado.nextLine();
        System.out.println("¿Cuántos años de experiencia tienes? (contesta con un número entero)");
        int experiencia = teclado.nextInt();

        //operaciones matemáticas
        //suma
        int numero1 = 5;
        int numero2 = 2;
                        //   5     +     2
        System.out.println(numero1 + numero2);
        //guardamos el resultado de la suma en una variable ANTES de mostrar por consola
        int resultadoSuma = numero1 + numero2;
        System.out.println(resultadoSuma);
        //resta
        System.out.println(numero1 - numero2);
        //multiplicacion
        System.out.println(numero1 * numero2);
        //division -> por defecto hace division de numeros enteros mostrando resultado entero
        System.out.println(numero1 / numero2);
        int resultadoDivision = numero1 / numero2;
        System.out.println(resultadoDivision);
        double resultadoDivision2 =  (double) numero1 / numero2;
        System.out.println(resultadoDivision2);
        //operacion módulo -> nos da el resto de una división
        System.out.println(numero1 % numero2);









    }
}
