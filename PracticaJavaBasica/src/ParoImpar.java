import java.util.Scanner;

public class ParoImpar {
    /**
     * Ejercicio 3: Número par o impar
     * 🎯 Objetivo: Uso de if y operadores lógicos.
     * Pide al usuario un número entero y muestra si es par o impar.
     * 💡 Extra: Indica también si es positivo, negativo o cero.
     * */
    public void NumeroParImpar(){

        Scanner sc = new Scanner(System.in);
        int numero ;
        System.out.println("Ingresa un numero si es par o impar");
        numero = sc.nextInt();
        //System.out.println("la operacion es "+numero%2);
        if (numero>=0 && numero%2==0){
            System.out.println("El numero "+numero+" es positivo "+" y "+" es par");
        }else if (numero >=0 && numero%3 == 0){
            System.out.println("El numero "+ numero +" es positivo "+" y "+" es impar");
        }else if(numero<=0 && numero%2==0){
            System.out.println("El numero "+numero+" es negativo "+" y "+" es par");
        } else if (numero <=0 && numero%3 == 0) {
            System.out.println("El numero "+ numero +" es negativo "+" y "+" es impar");
        }else {
            System.out.println("El numero : " + numero +" no es par o impar ");
        }

    }
}
