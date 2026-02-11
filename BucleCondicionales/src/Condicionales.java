public class Condicionales {

    /**
     * Método principal de la aplicación
     * @param args - Argumentos de línea de comandos (no se usa en esta aplicación)
     */
    public static void main(String[] args) {

        // === Explicación breve ===
        // Los condicionales permiten ejecutar código dependiendo
        // de si una condición es verdadera o falsa.
        // Tipos principales: if, if-else, else-if, switch y operador ternario.

        // === Ejemplos de Condicionales ===

        // if
        int edad = 20;
        if (edad >= 18) {
            System.out.println("Eres mayor de edad.");
        }

        // if - else
        if (edad >= 20) {
            System.out.println("Eres mayor de edad.");
        } else {
            System.out.println("Eres menor de edad.");
        }

        // operador ternario
        String mensaje = (edad >= 18) ? "Eres mayor de edad." : "Eres menor de edad.";
        System.out.println(mensaje);

        int numero = -5;
        String tipo = (numero >= 0) ? "Positivo" : "Negativo";
        System.out.println("El número es: " + tipo);

        // if - else if - else
        int nota = 75;
        if (nota >= 90) {
            System.out.println("Excelente");
        } else if (nota >= 70) {
            System.out.println("Aprobado");
        } else {
            System.out.println("Reprobado");
        }

        // switch moderno (Java 14+)
        int dia = 3;

        // Mala implementación con muchos if aislados
        if (dia == 1){
            System.out.println("Lunes");
        }
        if (dia == 2){
            System.out.println("Martes");
        }
        if (dia == 3){
            System.out.println("Miercoles");
        }
        if (dia == 4){
            System.out.println("Jueves");
        }
        if (dia == 5){
            System.out.println("viernes");
        } else {
            System.out.println("Fin de Semana");
        }

        // Implementación correcta con switch
        switch (dia) {
            case 1 -> System.out.println("Lunes");
            case 2 -> System.out.println("Martes");
            case 3 -> System.out.println("Miércoles");
            case 4 -> System.out.println("Jueves");
            case 5 -> System.out.println("Viernes");
            default -> System.out.println("Fin de semana");
        }

        // Buenas prácticas

        int x = 1;
        int y = 2;
        int z = 3;
        int w = 4;

        // Mala práctica: condición difícil de leer
        if (x == 1 && y != 2 || z == 3 && w < 5) {
            // Código
        }

        // Mejor práctica
        boolean cumpleCondicion = (x == 1 && y != 2) || (z == 3 && w < 5);
        if (cumpleCondicion) {
            System.out.println("Condición válida");
        }

        // Evitar anidaciones innecesarias
        boolean tieneIdentificacion = false;

        // Difícil de leer
        if (edad >= 18) {
            if (tieneIdentificacion) {
                System.out.println("Puede entrar.");
            }
        }

        // Mejor
        if (edad >= 18 && tieneIdentificacion) {
            System.out.println("Puede entrar.");
        }

        // Consideraciones:
        // - Usar switch en lugar de muchos else if.
        // - Usar el operador ternario solo en casos simples.
        // - Priorizar legibilidad.
    }



}
