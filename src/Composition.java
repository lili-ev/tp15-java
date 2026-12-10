
import java.util.function.Function;

public class Composition {

    public static void main(String[] args) {

        // Fonction 1 : Doubler un nombre
        Function<Integer, Integer> doubler = n -> n * 2;

        // Fonction 2 : Ajouter 1
        Function<Integer, Integer> ajouterUn = n -> n + 1;


        // 1. doubler puis ajouterUn
        Function<Integer, Integer> pipeline1 =
                doubler.andThen(ajouterUn);

        System.out.println("Pipeline 1 (5) : " + pipeline1.apply(5));


        // 2. ajouterUn puis doubler
        Function<Integer, Integer> pipeline2 =
                doubler.compose(ajouterUn);

        System.out.println("Pipeline 2 (5) : " + pipeline2.apply(5));

    }
}
