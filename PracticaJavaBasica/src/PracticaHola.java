import java.time.LocalDate;
import java.util.Scanner;

public class PracticaHola {

    public PracticaHola() {
    }


    /**
     * Ejercicio 1: Hola, programador
     * 🎯 Objetivo: Aprender a usar System.out.println y leer datos con Scanner.
     * Crea un programa que pida tu nombre y edad por consola, y luego imprima un mensaje como
     * "Hola, Carlos. Tienes 25 años. ¡Bienvenido a Java!"
     * 💡 Extra: Calcula en qué año de nacimiento y muéstralo también.
     * "Hola, Carlos. Tienes 25 años. ¡Bienvenido a Java!, naciste en el año 2000"
     */
    public void hola() {

    Scanner sc = new Scanner(System.in);

    System.out.println("Cual es tu nombre");
    String nombre = sc.nextLine();
    System.out.println("Cual es tu edad " + nombre);
    int edad = sc.nextInt();

    int añoActual = LocalDate.now().getYear();
    int añoNacimiento = añoActual-edad;

    System.out.println(
            "Hola," + nombre +
              " Tienes: " + edad +
               " año.¡Bienvenido a java!, naciste en el año "
                    +añoNacimiento);


    }


}
