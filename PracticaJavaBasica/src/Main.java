import java.awt.*;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("===== MENU =====");
            System.out.println("1. Hola Mundo");
            System.out.println("2. Calculadora Simple");
            System.out.println("3. Par o Impar");
            System.out.println("4. Mayor de Tres Numeros");
            System.out.println("5. Contador");
            System.out.println("6. Tabla de Multiplicar");
            System.out.println("7. Numeros del 1 al 100");
            System.out.println("8. Suma Hasta No");
            System.out.println("9. Adivina el Numero");
            System.out.println("10.Menu Interactivo");
            System.out.println("0. Salir");
            System.out.print("Elige una opcion: ");

            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    PracticaHola hola1 = new PracticaHola();
                    hola1.hola();
                    break;

                case 2:
                    CalculadoraSimple cal = new CalculadoraSimple();
                    cal.CalculSimp();
                    break;

                case 3:
                    ParoImpar paroImpar = new ParoImpar();
                    paroImpar.NumeroParImpar();
                    break;

                case 4:
                    MayorTresNumeros mayorTresNumeros = new MayorTresNumeros();
                    mayorTresNumeros.TresNumerosMayor();
                    break;

                case 5:
                    Contador contador = new Contador();
                    contador.ContadorNumero();
                    break;

                case 6:
                    TablaMultiplicar tablMulti = new TablaMultiplicar();
                    tablMulti.TbalasMultiplicar();
                    break;

                case 7:
                    Numero1al100 num1al100 = new Numero1al100();
                    num1al100.Numerode1al100();
                    break;
                case 8:
                    SumaHastaNo sumaHastaNo = new SumaHastaNo();
                    sumaHastaNo.sumaHastaNo();
                    break;
                case 9:
                    AdivinaNumero adivina = new AdivinaNumero();
                    adivina.AdivinaNumero();
                    break;
                case 10:
                    MenuInteractivo menu = new MenuInteractivo();
                    menu.MenuInteractivo();
                    break;
                case 0:
                    System.out.println("Saliendo del programa...");
                    break;

                default:
                    System.out.println("Opcion no valida");
            }

            System.out.println();

        } while (opcion != 0);
    }
/*
        PracticaHola hola1 = new PracticaHola();
        hola1.hola();
        CalculadoraSimple cal = new CalculadoraSimple();
        cal.CalculSimp();

        ParoImpar paroImpar = new ParoImpar();
        paroImpar.NumeroParImpar();

        MayorTresNumeros mayorTresNumeros = new MayorTresNumeros();
        mayorTresNumeros.TresNumerosMayor();

        Contador contador= new Contador();
        contador.ContadorNumero();

        TablaMultiplicar tablMulti= new TablaMultiplicar();
        tablMulti.TbalasMultiplicar();

        Numero1al100 num1al100 = new Numero1al100();
        num1al100.Numerode1al100();

        SumaHastaNo sumaHastaNo = new SumaHastaNo();
        sumaHastaNo.sumaHastaNo();
        AdivinaNumero adivina = new AdivinaNumero();
        adivina.AdivinaNumero();
        MenuInteractivo menu = new MenuInteractivo();
        menu.MenuInteractivo();
       */
}