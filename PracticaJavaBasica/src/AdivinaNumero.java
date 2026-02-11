import java.util.Scanner;

public class AdivinaNumero {

    /**
     * Ejercicio 9: Adivina el número
     * 🎯 Objetivo: Bucles, operadores relacionales y aleatorios.
     * Genera un número aleatorio entre 1 y 50. El usuario debe adivinarlo. Después de cada intento, muestra si el número es mayor o menor.
     * 💡 Extra: Cuenta el número de intentos usados.*/
    public void AdivinaNumero(){
        Scanner sc = new Scanner(System.in);
        int numeroSecreto = (int)(Math.random()*50)+1;
        int numeroUsuario;
        int intentos=0;
        boolean acerto = false;
        while (!acerto){
            System.out.println("Ingresa el numero: ");
            numeroUsuario= sc.nextInt();
            intentos++;

            if (numeroUsuario==numeroSecreto){
                acerto=true;
                System.out.println("¡Felicidades! Adivinastes el numero "
                        + numeroSecreto + " en  "+intentos+" intentos");
            }else if(numeroUsuario < numeroSecreto){
                System.out.println("El numero secreto es Mayor");
            }
            else {
                System.out.println("El numero secreto es Mayor");
            }
        }
        
    }
}
