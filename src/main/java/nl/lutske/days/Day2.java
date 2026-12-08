package nl.lutske.days;

import java.io.IOException;
import java.nio.file.Files;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

import static nl.lutske.helpers.Helper.getPath;

public class Day2 implements Day {
    public static final int COLOUR_LENGTH = 6;
    public String inputPart1 = "input/input-day2-part1.txt";
    public String inputPart2 = inputPart1;

    private static final String WAYPOINTS = "roygbv";
    private static final String R = "r";
    private static final String O = "o";
    private static final String Y = "y";
    private static final String G = "g";
    private static final String B = "b";
    private static final String V = "v";

    private enum Waypoints {
        R, O, Y, G, B, V
    }

    @Override
    public String calculateSolutionPart1() throws IOException {
        return String.valueOf(solvePart1(Files.readString(getPath(inputPart1))));
    }

    public int solvePart1(String instructions) {
        int travelDistance = 0;
        int currentPosition = 0;

        for (char instruction : instructions.toCharArray()) {
            int targetPosition = WAYPOINTS.indexOf(instruction);
            int distance = targetPosition - currentPosition;

            if (distance <= 0) {
                distance = distance + 6;
            }

            travelDistance = travelDistance + distance;
            currentPosition = targetPosition;
        }

        return travelDistance;
    }

    @Override
    public String calculateSolutionPart2() throws IOException {
        return String.valueOf(solvePart2(Files.readString(getPath(inputPart2))));
    }

    public int solvePart2(String instructions) {
        int travelDistance = 0;
        int currentPosition = 0;
        StringBuilder rearrangedInstruction = new StringBuilder();

        HashMap<String, Long> letterCounter = new HashMap<>();
        letterCounter.put(R, 0L);
        letterCounter.put(O, 0L);
        letterCounter.put(Y, 0L);
        letterCounter.put(G, 0L);
        letterCounter.put(B, 0L);
        letterCounter.put(V, 0L);

        for (char instruction : instructions.toCharArray()) {
            letterCounter.compute(String.valueOf(instruction), (k, letterCount) -> letterCount + 1L);
        }

        while (stillLettersLeft(letterCounter)) {
            Map.Entry<String, Long> furthestLetter = getFurthestLetter(currentPosition, letterCounter);
            int distance = Math.toIntExact(furthestLetter.getValue());
            String letter = furthestLetter.getKey();

            travelDistance = travelDistance + distance;
            currentPosition = WAYPOINTS.indexOf(letter);
            rearrangedInstruction.append(letter);
            letterCounter.put(letter, letterCounter.get(letter) - 1L);
        }

        System.out.println("Rearranged instructions " + rearrangedInstruction);

        return travelDistance;
    }

    private Map.Entry<String, Long> getFurthestLetter(int currentPosition, HashMap<String, Long> letterCounter) {
        HashMap<String, Long> letterDistance = new HashMap<>();
        calculateDistance(R, currentPosition, letterDistance, letterCounter);
        calculateDistance(O, currentPosition, letterDistance, letterCounter);
        calculateDistance(Y, currentPosition, letterDistance, letterCounter);
        calculateDistance(G, currentPosition, letterDistance, letterCounter);
        calculateDistance(B, currentPosition, letterDistance, letterCounter);
        calculateDistance(V, currentPosition, letterDistance, letterCounter);

        return Collections.max(letterDistance.entrySet(), Map.Entry.comparingByValue());
    }

    private static void calculateDistance(String letter, int currentPosition, HashMap<String, Long> letterDistance, HashMap<String, Long> letterCounter) {
        if (letterCounter.get(letter) > 0) {
            var distance = (long) WAYPOINTS.indexOf(letter) - currentPosition;
            if (distance <= 0) {
                distance = distance + 6;
            }
            letterDistance.put(letter, distance);
        } else {
            letterDistance.remove(letter);
        }
    }


    private boolean stillLettersLeft(HashMap<String, Long> letterCounter) {
        Long numberOfLetters = 0L;
        for (Long l : letterCounter.values()) {
            numberOfLetters += l;
        }
        return numberOfLetters > 0;
    }


    @Override
    public int getDayNumber() {
        return 2;
    }
}
