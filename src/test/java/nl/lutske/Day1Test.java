package nl.lutske;

import nl.lutske.days.Day1;
import org.junit.Test;

import java.io.IOException;

import static org.junit.Assert.assertEquals;

public class Day1Test {

    Day1 day1 = new Day1();

    @Test
    public void testWithExampleFilePart1() throws IOException {
        String expected = "186276";

        day1.inputPart1 = "day1-example1-part1.txt";
        String output = day1.calculateSolutionPart1();

        assertEquals(expected, output);
    }

    @Test
    public void testWithExampleFilePart2() throws IOException {
        String expected = "193050";

        day1.inputPart1 = "day1-example1-part1.txt";
        String output = day1.calculateSolutionPart2();

        assertEquals(expected, output);
    }
}