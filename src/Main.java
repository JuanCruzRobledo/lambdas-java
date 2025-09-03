import java.util.Arrays;
import java.util.List;
import java.util.function.Function;

/**
 * Esta clase demuestra el uso de funciones normales,
 * expresiones lambda y Streams en Java.
 */
public class Main {

    /**
     * El método 'main' es el punto de entrada principal
     * para la ejecución del programa.
     *
     * @param args Los argumentos de la línea de comandos (no se usan en este ejemplo).
     */
    public static void main(String[] args) {

        // --- 1. Demostración de una función normal ---

        // Llamada a un método estático tradicional llamado 'duplicar'.
        // Este método toma un entero como entrada y devuelve el doble de su valor.
        System.out.println("--- Función normal ---");
        System.out.println(duplicar(5)); // Salida: 10
        System.out.println(); // Salto de línea para una mejor presentación

        // --- 2. Demostración de una expresión lambda con 'Function' ---

        // Se declara una variable de tipo 'Function' que toma un 'Integer'
        // como argumento y devuelve un 'Integer'.
        // La expresión lambda `(numero) -> numero * 2` es la implementación
        // del método abstracto `apply` de la interfaz `Function`.
        System.out.println("--- Expresión lambda ---");
        Function<Integer, Integer> duplicarLambda = (numero) -> numero * 2;

        // Se usa el método `apply()` de la interfaz `Function` para
        // ejecutar la expresión lambda.
        System.out.println(duplicarLambda.apply(5)); // Salida: 10
        System.out.println();

        // --- 3. Demostración de una expresión lambda con 'forEach' ---

        // Se crea una lista de números enteros.
        System.out.println("--- forEach con lambda ---");
        List<Integer> numeros = Arrays.asList(1, 2, 3, 4, 5);

        // Se usa el método `forEach` para iterar sobre la lista.
        // La expresión lambda `n -> System.out.println(n * 2)`
        // se ejecuta para cada elemento 'n' de la lista, imprimiendo
        // el doble de cada número.
        numeros.forEach(n -> System.out.println(n * 2)); // Salida: 2, 4, 6, 8, 10
        System.out.println();

        // --- 4. Demostración de una expresión lambda con Streams ---

        // Se crea una lista de nombres.
        System.out.println("--- Streams con lambda ---");
        List<String> nombres = Arrays.asList("Ana", "Pedro", "Alberto", "Juan");

        // Se procesa la lista con un pipeline de Streams.
        nombres.stream()
                // El método `filter` crea un nuevo Stream que solo contiene
                // los nombres que comienzan con la letra 'A'.
                // La lambda `nombre -> nombre.startsWith("A")` es el predicado de filtrado.
                .filter(nombre -> nombre.startsWith("A"))

                // El método `map` transforma cada elemento del Stream.
                // La lambda `nombre -> nombre.toUpperCase()` convierte cada nombre
                // restante a mayúsculas.
                .map(nombre -> nombre.toUpperCase())

                // El método `forEach` es una operación terminal que
                // imprime cada elemento final del Stream.
                // La lambda `nombre -> System.out.println(nombre)` imprime
                // cada nombre transformado.
                .forEach(nombre -> System.out.println(nombre)); // Salida: ANA, ALBERTO
    }

    /**
     * Este es un método estático tradicional que toma un entero.
     *
     * @param numero El número entero que se va a duplicar.
     * @return El doble del número de entrada.
     */
    public static int duplicar(int numero) {
        return numero * 2;
    }
}
