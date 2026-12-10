
import java.util.function.Predicate;
import java.util.function.Function;
import java.util.function.Consumer;
import java.util.function.Supplier;

public class InterfacesStandard {

    public static void main(String[] args) {

        // 1. Predicate : Tester si un nombre est pair
        Predicate<Integer> estPair = n -> n % 2 == 0;

        System.out.println("4 est pair ? " + estPair.test(4));

        // 2. Function : Doubler un nombre
        Function<Integer, Integer> doubler = n -> n * 2;

        System.out.println("Double de 5 : " + doubler.apply(5));

        // 3. Consumer : Afficher un message
        Consumer<String> afficher = msg -> System.out.println("Message : " + msg);

        afficher.accept("Bonjour");

        // 4. Supplier : Fournir une valeur
        Supplier<Integer> fournirNombre = () -> 10;

        System.out.println("Nombre fourni : " + fournirNombre.get());
    }
}
