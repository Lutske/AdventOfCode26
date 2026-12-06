package nl.lutske.days;

import java.io.IOException;
import java.nio.file.Files;

import static nl.lutske.helpers.Helper.getPath;

public class Day2 implements Day {
    public static final int COLOUR_LENGTH = 6;
    public String inputPart1 = "input/input-day2-part1.txt";
    public String inputPart2 = inputPart1;

    private static final String WAYPOINTS = "roygbv";

    @Override
    public String calculateSolutionPart1() throws IOException {
        return String.valueOf(solvePart1(Files.readString(getPath(inputPart1))));
    }

    public int solvePart1(String instructions) {
        int traveldistance = 0;

        for (char instruction : instructions.toCharArray()) {
            int div = Math.floorDiv(traveldistance, COLOUR_LENGTH);

            int i;

            if (div == 0) {
                i = WAYPOINTS.indexOf(instruction);
            } else {
                char charAt = WAYPOINTS.charAt(div);
                if (charAt == instruction) {
                    traveldistance = traveldistance + 1;
                    continue;
                } else {
                    i = WAYPOINTS.indexOf(instruction);
                    if (i > div) {
                        i = i - div;
                    }
                }
            }

            if (i == 0) {
                traveldistance = traveldistance + 6;
            } else {
                traveldistance = traveldistance + i;
            }

        }

        return traveldistance;
    }

    @Override
    public String calculateSolutionPart2() throws IOException {
        var solution = 0;
        return String.valueOf(solution);
    }


    @Override
    public int getDayNumber() {
        return 2;
    }
}
