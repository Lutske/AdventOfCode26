package nl.lutske.days;

import java.io.IOException;
import java.util.HashSet;

import static nl.lutske.helpers.Helper.getPath;
import static nl.lutske.helpers.Helper.readGrid;

public class Day3 implements Day {
    public String inputPart1 = "input/input-day3-part1.txt";
    public String inputPart2 = inputPart1;


    @Override
    public String calculateSolutionPart1() throws IOException {
        return String.valueOf(solvePart1(readGrid(getPath(inputPart1))));
    }

    public int solvePart1(String[][] map) {
        int numberOfSquares = 0;

        for (int row = 0; row < map.length; row++) {
            for (int col = 0; col < map[row].length; col++) {
                if (isATree(map, row, col)) {
                    var d = 1;

                    while (d < map.length) {
                        if (isASquare(map, row, col, d)) {
                            numberOfSquares++;
                        }
                        d++;
                    }
                }
            }
        }

        return numberOfSquares;
    }

    private static boolean isATree(String[][] map, int row, int col) {
        return "#".equals(map[row][col]);
    }

    private boolean isASquare(String[][] map, int row, int col, int d) {
        boolean linksBoven = isATree(map, row, col);
        boolean rechtsBoven = col + d < map.length && isATree(map, row, col + d);
        boolean linksOnder = row + d < map.length && isATree(map, row + d, col);
        boolean rechtsOnder = col + d < map.length && row + d < map.length && isATree(map, row + d, col + d);

        return linksBoven && rechtsBoven && linksOnder && rechtsOnder;
    }

    record Tree(int row, int col) {
    }

    @Override
    public String calculateSolutionPart2() throws IOException {
        return String.valueOf(solvePart2(readGrid(getPath(inputPart2))));
    }

    public int solvePart2(String[][] map) {
        HashSet<Tree> trees = getAllTrees(map);
        int count = 0;

        for (Tree treeA : trees) {
            for (Tree treeB : trees) {
                if (treeA.equals(treeB)) {
                    continue;
                }

                int deltaRow = treeB.row - treeA.row;
                int deltaCol = treeB.col - treeA.col;

                int rowC = treeA.row + deltaCol;
                int colC = treeA.col - deltaRow;
                Tree treeC = new Tree(rowC, colC);

                int rowD = treeB.row + deltaCol;
                int colD = treeB.col - deltaRow;
                Tree treeD = new Tree(rowD, colD);

                if (trees.contains(treeC) && trees.contains(treeD)) {
                    count++;
                }
            }
        }

        return count / 4;
    }

    private HashSet<Tree> getAllTrees(String[][] map) {
        HashSet<Tree> trees = new HashSet<>();

        for (int row = 0; row < map.length; row++) {
            for (int col = 0; col < map[row].length; col++) {
                if (isATree(map, row, col)) {
                    trees.add(new Tree(row, col));
                }
            }
        }

        return trees;
    }


    @Override
    public int getDayNumber() {
        return 3;
    }
}
