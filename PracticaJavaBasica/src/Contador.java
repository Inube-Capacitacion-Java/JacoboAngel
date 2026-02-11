import java.util.Scanner;

public class Contador {

    /**
     * Ejercicio 5: Contador de números
     * 🎯 Objetivo: Uso de bucles for y contadores.
     * Pide un número N y muestra todos los números del 1 al N.
     * 💡 Extra: Muestra también la suma total de esos números.*/

    public  void ContadorNumero(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingresa el numero a contar");
        int numContador;
        numContador= sc.nextInt();
        System.out.println("Los numeros del  1 al "+numContador+" son:");
        int suma=0;
        for (int i = 1; i <= numContador; i++) {
            System.out.println(i+" ");

        }
        for (int j = 0; j <=numContador; j++) {
            suma+=j;
        }
        System.out.println("La suma es: "+suma);
    }
}
