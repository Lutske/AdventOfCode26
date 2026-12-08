package nl.lutske;

import nl.lutske.days.Day3;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.io.IOException;

import static org.junit.Assert.assertEquals;

public class Day3Test {

    Day3 day3 = new Day3();

    @ParameterizedTest
    @CsvSource({
            "1, 1",
            "2, 1",
            "3, 1",
            "4, 1",
            "5, 2",
            "6, 2",
            "7, 2",
            "8, 2",
            "9, 5",
            "10, 30",
    })
    public void testWithExampleFilePart1(int testFileNumber, String expected) throws IOException {
        day3.inputPart1 = "day3-example" + testFileNumber + "-part1.txt";
        String output = day3.calculateSolutionPart1();

        assertEquals(expected, output);
    }

    @ParameterizedTest
    @CsvSource({
            "1, 1",
            "2, 1",
            "3, 1",
            "4, 1",
            "5, 6",
            "6, 6",
            "7, 5",
            "8, 196",
    })
    public void testWithExampleFilePart2(int testFileNumber, String expectedSquares) throws IOException {
        day3.inputPart2 = "day3-example" + testFileNumber + "-part2.txt";
        String actualSquares = day3.calculateSolutionPart2();

        assertEquals(expectedSquares, actualSquares);
    }
}