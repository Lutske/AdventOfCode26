package nl.lutske.helpers;

import nl.lutske.days.Day1;

import java.io.IOException;
import java.net.URISyntaxException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Objects;

public class Helper {

    public static Path getPath(String pathInResources) {
        try {
            return Paths.get(Objects.requireNonNull(Day1.class.getClassLoader()
                            .getResource(pathInResources))
                    .toURI());
        } catch (URISyntaxException e) {
            throw new RuntimeException(e);
        }
    }

    public static String[][] readGrid(Path path) throws IOException {
        try (var lines = Files.lines(path)) {
            return lines
                    .map(line -> line.split(""))
                    .toArray(String[][]::new);
        }
    }
}
