import java.util.Scanner;

public class MenuInteractivo {

    /**
     * Ejercicio 10: Menú interactivo
     * 🎯 Objetivo: Combinar while, switch y Scanner.
     * Crea un menú que muestre opciones como:
     * 1️⃣ Sumar dos números
     * 2️⃣ Restar
     * 3️⃣ Multiplicar
     * 4️⃣ Salir
     * El programa se repite hasta que el usuario elija salir.
     * */
    public void MenuInteractivo(){

        Scanner sc = new Scanner(System.in);
        int opcion=0;

        while (opcion !=5){
            System.out.println("!Bienvenido a la calculadora escoje una opcion!");
            System.out.println("" +
                    "Opcion 1 sumar dos numeros\n" +
                    "Opcion 2 resta dos numeros\n" +
                    "Opcion 3 multiplicación dos numeros\n" +
                    "Opcion 4 división (manejando el caso de división entre 0)\n"+
                    "Opcion 5 salir ..");
            int numero1,numero2,resta = 0,multiplicacion,suma;
            opcion=sc.nextInt();

            switch(opcion){
                case 1:
                    System.out.println("Ingresa el primer numero");
                    numero1= sc.nextInt();
                    System.out.println("Ingresa el segundo numero");
                    numero2= sc.nextInt();
                    suma=numero1+numero2;
                    System.out.println("La suma de "+numero1+" + "+numero2 +" Es igual a "+ suma);
                    break;
                case 2:
                    System.out.println("Ingresa el primer numero");
                    numero1= sc.nextInt();
                    System.out.println("Ingresa el segundo numero");
                    numero2= sc.nextInt();
                    System.out.println("La resta "+numero1+"-"+numero2 +" Es igual a "+ resta);
                    break;
                case 3:
                    System.out.println("Ingresa el primer numero");
                    numero1= sc.nextInt();
                    System.out.println("Ingresa el segundo numero");
                    numero2= sc.nextInt();
                    multiplicacion=numero1*numero2;
                    System.out.println("La multiplicacion "+numero1+"X"+numero2 +" Es igual a "+ multiplicacion);
                    break;
                case 4:
                    System.out.println("Ingresa el primer numero");
                    numero1= sc.nextInt();
                    System.out.println("Ingresa el segundo numero");
                    numero2= sc.nextInt();
                    double division= (double) numero1/numero2;
                    System.out.println("La multiplicacion "+numero1+"/"+numero2 +" Es igual a "+ division);
                    break;
                default:
                    System.out.println("Saliendo del programa...");
                    break;
            }
        }

    }
}
