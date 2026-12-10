
import java.util.function.IntUnaryOperator;

public class CaptureLambda {

    public static void main(String[] args) {

        // Variable extérieure
        int multiplicateur = 5;

        // Capture de la variable multiplicateur
        IntUnaryOperator multiplier = n -> n * multiplicateur;

        // Affichage du résultat
        System.out.println("10 * 5 = " + multiplier.applyAsInt(10));

        // Ne pas modifier multiplicateur après sa capture
        // multiplicateur = 10; // Erreur de compilation

    }
}
