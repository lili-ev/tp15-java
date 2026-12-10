
public class TestTriFunction {

    public static void main(String[] args) {

        // Fonction qui additionne trois nombres
        TriFunction<Integer, Integer, Integer, Integer> somme =
                (a, b, c) -> a + b + c;

        // Fonction qui double le résultat
        TriFunction<Integer, Integer, Integer, Integer> sommeDoublee =
                somme.andThen(n -> n * 2);

        // Affichage des résultats
        System.out.println("Somme : " + somme.apply(1, 2, 3));

        System.out.println("Somme doublée : "
                + sommeDoublee.apply(1, 2, 3));
    }
}
