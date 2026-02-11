public class Numero1al100 {

    /***
     * Ejercicio 7: Números pares entre 1 y 100
     * 🎯 Objetivo: Bucles y condiciones.
     * Imprime todos los números pares entre 1 y 100.
     * 💡 Extra: Cuenta cuántos pares hay y muéstralo al final.*/

    public void Numerode1al100(){

      int contador =0;

        for (int i = 1; i <=100; i++) {
            if (i%2==0){
                System.out.println("Los numero par es: "+i);
                contador++;
            }
        }
        System.out.println("Cantidad de numeros pare: "+contador);
        /*
        int j =1;
        int cont=0;
        while (j<=100){
            if (j%2==0){
                System.out.println("Los numero par es: "+j);
                cont++;
            }
            j++;
        }
        System.out.println("Cantidad de numeros pare: "+cont);
         */
    }
}
