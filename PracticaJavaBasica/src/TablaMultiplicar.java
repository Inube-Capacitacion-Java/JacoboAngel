import java.util.Scanner;

public class TablaMultiplicar {

    /**
     * Ejercicio 6: Tabla de multiplicar
     * 🎯 Objetivo: Bucles y formato de salida.
     * Pide un número y muestra su tabla de multiplicar del 1 al 10.
     * 💡 Extra: Permite al usuario elegir hasta qué número mostrar la tabla.
     * validacion de datos y tipo de strin mayuscaula y minuscla
     * */

    public void TbalasMultiplicar(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingresa el numero de Tbala de Multiplicar");
        int NumeroTabla = sc.nextInt();
        System.out.println("Ingresa la base de multiplicar 10..20..100");
        int Limite=sc.nextInt();

        for (int i = 1; i <=Limite; i++) {
               System.out.println(NumeroTabla+" x "+i+"="+(NumeroTabla*i));
        }
    }
}
