import java.util.Scanner;

public class SumaHastaNo {
    /***
     * Ejercicio 8: Suma hasta que el usuario diga “no”
     * 🎯 Objetivo: Uso de bucle while y condiciones lógicas.
     * El programa debe pedir números y sumarlos hasta que el usuario escriba “no” para terminar.
     * 💡 Extra: Muestra cuántos números ingresó el usuario.*/
    public  void sumaHastaNo(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Inicializa");
        int suma=0;
        int contador=0;
        int i=1;
        String respuesta="si";
        do{
            System.out.println("Ingresa un numero para sumar");
            int numero = sc.nextInt();
            suma +=numero;
            contador++;
            System.out.println("¿Deseas ingresando otro numero (si/no)");
            respuesta = sc.next();
        }while(respuesta.equalsIgnoreCase("si"));
        System.out.println("Suma total "+ suma);
        System.out.println("Total de numeros ingresados "+contador);
    }
}
