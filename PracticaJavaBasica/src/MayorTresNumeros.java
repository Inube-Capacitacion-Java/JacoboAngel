import java.util.*;

public class MayorTresNumeros {

    /**
     * Ejercicio 4: Mayor de tres números
     🎯 Objetivo: Uso de condicionales anidados o Math.max.
     Pide tres números e imprime cuál es el mayor.
     💡 Extra: Indica si hay números iguales entre ellos.**/
    public void TresNumerosMayor(){

        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> numeros = new ArrayList<>();
        System.out.println("¿Cuantos numeros quieres Ingresar");
        int cantidad;
        cantidad=sc.nextInt();

        for (int i=0; i<cantidad;i++){
            System.out.println("Ingresa el numero "+(i+1)+":");
            numeros.add(sc.nextInt());
        }

        int mayor = Collections.max(numeros);
        System.out.println("Los numeros de lalista son: "+numeros);
        System.out.println("El numero mayor es: "+mayor);

        //Detectar repetidos
        Set<Integer> set = new HashSet<>(numeros);

        if(set.size()<numeros.size()){
            System.out.println("Hay numeros repetidos.");
        }else {
            System.out.println("No hay numeros repetidos");
        }


    }
}
