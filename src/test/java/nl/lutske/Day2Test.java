package nl.lutske;

import nl.lutske.days.Day2;
import org.junit.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.io.IOException;

import static org.junit.Assert.assertEquals;

public class Day2Test {

    Day2 day2 = new Day2();

    @ParameterizedTest
    @CsvSource({
            "roygbv, 11",
            "vbgyor, 30",
            "vvvvvv, 35",
            "r, 6",
            "o, 1",
            "v, 5",
            "rr, 12"
    })
    public void testWithExampleFilePart1(String input, int expected) throws IOException {
        int output = day2.solvePart1(input);

        assertEquals(expected, output);
    }


    @Test
    public void testWithExampleFilePart2() throws IOException {
        String expected = "";

        day2.inputPart2 = "day2-example1-part2.txt";
        String output = day2.calculateSolutionPart2();

        assertEquals(expected, output);
    }
}