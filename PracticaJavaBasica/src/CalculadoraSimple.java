import java.util.Scanner;

public class CalculadoraSimple {

    /**Ejercicio 2: Calculadora simple
     🎯 Objetivo: Operadores aritméticos y lectura de datos.
     Solicita dos números y muestra:
     La suma
     La resta
     La multiplicación
     La división (manejando el caso de división entre 0)
     💡 Extra: Permite al usuario elegir la operación mediante un menú (switch).
     */

    public void CalculSimp(){

        Scanner sc = new Scanner(System.in);

        System.out.println("!Bienvenido a la calculadora escoje una opcion!");
        System.out.println("" +
                "Opcion 1  suma\n" +
                "Opcion 2 resta\n" +
                "Opcion 3 multiplicación\n" +
                "Opcion 4 división (manejando el caso de división entre 0)");
        int opcion=0,numero1,numero2,resta = 0,multiplicacion,suma;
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
                System.out.println("La multiplicacion "+numero1+"X"+numero2 +" Es igual a "+ division);
                break;
          default:
              System.out.println("Opcion no valida");
        }

    }
}
