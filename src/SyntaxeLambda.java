
import java.util.function.Function;
import java.util.function.BiFunction;

public class SyntaxeLambda {

    public static void main(String[] args) {

        // 1. Lambda avec un seul paramètre
        Function<Integer, Integer> carre = n -> n * n;

        System.out.println("Carré de 4 : " + carre.apply(4));


        // 2. Lambda avec plusieurs paramètres
        BiFunction<Integer, Integer, Integer> somme = (a, b) -> a + b;

        System.out.println("Somme de 2 et 3 : " + somme.apply(2, 3));


        // 3. Lambda avec plusieurs instructions
        Function<Integer, String> description = n -> {

            String res = "Valeur : " + n;

            return res;
        };

        System.out.println(description.apply(10));

    }
}
