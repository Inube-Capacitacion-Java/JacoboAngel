import java.util.List;

public class Bucles {

    /**
     * Método principal de la aplicación
     * @param args - Argumentos de línea de comandos (no se usa en esta aplicación)
     */
    public static void main(String[] args) {

        // === Explicación breve ===
        // Los bucles permiten repetir una acción varias veces.
        // Tipos más usados: while, do-while, for clásico, for-each y Streams.

        // === Ejemplos de Bucles ===

        // While
        int contador = 1;
        while (contador <= 5) {
            System.out.println("Contador: " + contador);
            contador++; // importante para evitar bucle infinito
        }

        int conta = 10;

        while (conta >= 1) {
            System.out.println("Conta: " +conta);
            conta--; //para contar de forma descendente
        }
        // Do while
        int numero = 1;
        do {
            System.out.println("Número: " + numero);
            numero++;
        } while (numero <= 5);

        // For Clásico
        for (int i = 1; i <= 5; i++) {
            System.out.println("Iteración: " + i);
        }

        // for-each (enhanced for)
        String[] frutas = {"Manzana", "Banana", "Naranja", "Cereza"};
        for (String fruta : frutas) {
            System.out.println("Fruta: " + fruta);
        }

        List<String> nombres = List.of("Ana", "Pedro", "Luis", "Maria");

        // for-each para listas
        nombres.forEach(System.out::println);

        // for-each con lambda
        nombres.forEach(n -> System.out.println(n.toLowerCase()));

        // Stream forEach con lambda
        nombres.stream()
                .forEach(nombre -> System.out.println("Nombre: " + nombre));

        // Stream Filtrar y recorrer
        System.out.println("\nNombres con más de 3 letras:");
        nombres.stream()
                .filter(n -> n.length() > 3)
                .forEach(System.out::println);

        // Buenas prácticas:
        // - Usa for-each cuando no necesitas índices.
        // - Usa while o do-while cuando no sabes cuántas repeticiones habrá.
        // - Evita bucles infinitos → actualiza la condición dentro del ciclo.
        // - Prefiere Streams para filtrado, mapeo o transformaciones.
        // - Mantén la lógica dentro del bucle simple; extrae a métodos si es necesario.

    }

}
