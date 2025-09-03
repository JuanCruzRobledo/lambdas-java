import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<String> nombres = Arrays.asList("Ana", "Pedro", "Alberto", "Juan");

        nombres.stream()
                .filter(nombre -> nombre.startsWith("A"))
                .map(nombre -> nombre.toUpperCase())
                .forEach(nombre -> System.out.println(nombre));
    }

}
