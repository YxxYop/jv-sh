package org.yxx;

import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class ArrayTask {
    public static int[][] readArray(String fileName) throws IOException {
        List<int[]> rows = new ArrayList<>();
        for (String line : Files.readAllLines(Paths.get(fileName), StandardCharsets.UTF_8)) {
            if (!line.trim().isEmpty()) {
                rows.add(parseLine(line));
            }
        }
        return rows.toArray(new int[0][]);
    }

    public static void writeArray(String fileName, int[][] array) throws IOException {
        Path path = Paths.get(fileName);
        try (PrintWriter out = new PrintWriter(Files.newBufferedWriter(path, StandardCharsets.UTF_8))) {
            for (int[] row : array) {
                for (int j = 0; j < row.length; j++) {
                    out.print((j > 0 ? " " : "") + row[j]);
                }
                out.println();
            }
        }
    }

    public static boolean isRectangular(int[][] array) {
        for (int[] row : array) {
            if (row.length != array[0].length) {
                return false;
            }
        }
        return true;
    }

    public static void sortColumnsByRow(int[][] array, int rowIndex) {
        if (array.length == 0) {
            throw new IllegalArgumentException("Массив пуст");
        }
        if (!isRectangular(array)) {
            throw new IllegalArgumentException("Массив не прямоугольный");
        }
        if (rowIndex < 0 || rowIndex >= array.length) {
            throw new IllegalArgumentException("Номер строки должен быть от 1 до " + array.length);
        }

        for (int i = 0; i < array[0].length - 1; i++) {
            int min = findMinColumn(array[rowIndex], i);
            if (min != i) {
                swapColumns(array, i, min);
            }
        }
    }

    private static int[] parseLine(String line) {
        String[] parts = line.trim().split("\\s+");
        int[] row = new int[parts.length];
        for (int i = 0; i < parts.length; i++) {
            row[i] = Integer.parseInt(parts[i]);
        }
        return row;
    }

    private static int findMinColumn(int[] row, int from) {
        int min = from;
        for (int j = from + 1; j < row.length; j++) {
            if (row[j] < row[min]) {
                min = j;
            }
        }
        return min;
    }

    private static void swapColumns(int[][] array, int a, int b) {
        for (int[] row : array) {
            int tmp = row[a];
            row[a] = row[b];
            row[b] = tmp;
        }
    }
}
