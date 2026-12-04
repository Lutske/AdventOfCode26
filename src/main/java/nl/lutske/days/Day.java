package nl.lutske.days;

import java.io.IOException;

public interface Day {

    String inputPart1 = "input-day0-part1.txt" ;
    String inputPart2 = "input-day0-part2.txt";

    String calculateSolutionPart1() throws IOException;

    String calculateSolutionPart2() throws IOException;

    default String printSolution() throws IOException {
        return "Solution of Day " + getDayNumber() + "\npart 1 = " + calculateSolutionPart1() +
                "\npart 2 = " + calculateSolutionPart2();
    }

    int getDayNumber();
}
