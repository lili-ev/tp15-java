
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import java.util.stream.IntStream;

public class Memoizer {

    // Méthode générique qui mémorise les résultats
    public static <K, V> Function<K, V> memoize(Function<K, V> fonction) {

        Map<K, V> cache = new ConcurrentHashMap<>();

        return key -> cache.computeIfAbsent(key, fonction);
    }

    public static void main(String[] args) {

        // Fonction qui calcule la factorielle
        Function<Integer, Long> factorielle = n -> {
            System.out.println("Calcul de " + n + "!");

            return IntStream.rangeClosed(1, n)
                    .asLongStream()
                    .reduce(1L, (a, b) -> a * b);
        };

        // Création de la fonction avec cache
        Function<Integer, Long> factorielleMemo = memoize(factorielle);

        // Premier appel : calcul
        System.out.println(factorielleMemo.apply(5));

        // Deuxième appel : résultat récupéré du cache
        System.out.println(factorielleMemo.apply(5));
    }
}
