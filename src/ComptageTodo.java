
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.stream.LongStream;
import java.util.stream.Stream;

public class ComptageTodo {

    public static void main(String[] args) {

        try (Stream<Path> fichiers = Files.list(Path.of("src"))) {

            long totalTodo = fichiers
                    // Garder uniquement les fichiers Java
                    .filter(p -> p.toString().endsWith(".java"))

                    // Lire chaque fichier et compter les lignes contenant TODO
                    .flatMapToLong(p -> {
                        try {
                            return Files.lines(p)
                                    .filter(l -> l.contains("TODO"))
                                    .mapToLong(l -> 1L);

                        } catch (IOException e) {
                            System.err.println("Erreur de lecture : " + p);
                            return LongStream.empty();
                        }
                    })

                    // Calculer le total
                    .sum();

            System.out.println("Total de TODO : " + totalTodo);

        } catch (IOException e) {
            System.err.println("Erreur : " + e.getMessage());
        }
    }
}
