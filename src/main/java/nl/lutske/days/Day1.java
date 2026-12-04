package nl.lutske.days;

import java.io.IOException;
import java.nio.file.Files;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

import static nl.lutske.helpers.Helper.getPath;

public class Day1 implements Day {

    public String inputPart1 = "input/input-day1-part1.txt";
    public String inputPart2 = inputPart1;

    @Override
    public String calculateSolutionPart1() throws IOException {
        HashMap<Integer, Integer> numberCount = createNumberCount();
        List<Integer> max3Value = getMax3Value(numberCount);
        int solution = max3Value.get(0) * max3Value.get(1) * max3Value.get(2);
        return String.valueOf(solution);
    }

    @Override
    public String calculateSolutionPart2() throws IOException {
        HashMap<Integer, Integer> numberCount = createNumberCount();
        List<Integer> min3Value = getMin3Value(numberCount);
        int solution = min3Value.get(0) * min3Value.get(1) * min3Value.get(2);
        return String.valueOf(solution);
    }

    private HashMap<Integer, Integer> createNumberCount() throws IOException {
        HashMap<Integer, Integer> numberCount = new HashMap<>();

        try (Stream<String> stream = Files.lines(getPath(inputPart1))) {
            stream.forEach(line -> {
                Integer number = Integer.valueOf(line);
                if (numberCount.containsKey(number)) {
                    Integer count = numberCount.get(number);
                    numberCount.put(number, ++count);
                } else {
                    numberCount.put(number, 1);
                }
            });
        }
        return numberCount;
    }


    @Override
    public int getDayNumber() {
        return 1;
    }

    private List<Integer> getMax3Value(Map<Integer, Integer> map) {
        return map.entrySet().stream()
                .sorted(Map.Entry.<Integer, Integer>comparingByValue().reversed())
                .limit(3)
                .map(Map.Entry::getKey)
                .toList();
    }

    private List<Integer> getMin3Value(Map<Integer, Integer> map) {
        return map.entrySet().stream()
                .sorted(Map.Entry.<Integer, Integer>comparingByValue())
                .limit(3)
                .map(Map.Entry::getKey)
                .toList();
    }
}
