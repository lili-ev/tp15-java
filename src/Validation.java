
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class Validation {

    public static void main(String[] args) {

        // Liste des règles de validation
        List<Predicate<String>> regles = new ArrayList<>();

        // Règle 1 : l'email doit contenir @
        regles.add(email -> email.contains("@"));

        // Règle 2 : l'email doit avoir plus de 5 caractères
        regles.add(email -> email.length() > 5);

        // Règle 3 : l'email ne doit pas commencer par -
        regles.add(email -> !email.startsWith("-"));

        // Premier test
        String email = "user@example.com";

        boolean valide = regles.stream()
                .allMatch(regle -> regle.test(email));

        System.out.println("Email valide ? " + valide);

        // Deuxième test
        String emailInvalide = "-bad";

        boolean invalide = regles.stream()
                .allMatch(regle -> regle.test(emailInvalide));

        System.out.println("Email invalide ? " + invalide);
    }
}
