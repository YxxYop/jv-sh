package org.yxx;

import java.io.IOException;

public class Main {

    private static final String USAGE =
            "Использование: <input> <output> <row>\n"
            + "  или: -i <input> -o <output> -r <row>\n"
            + "  или: --input-file=<input> --output-file=<output> --row=<row>";

    public static void main(String[] args) {
        try {
            InputArgs params = parseCmdArgs(args);
            int[][] array = ArrayTask.readArray(params.inputFile);
            ArrayTask.sortColumnsByRow(array, params.row - 1);
            ArrayTask.writeArray(params.outputFile, array);
        } catch (IOException e) {
            System.err.println("Ошибка работы с файлом: " + e);
            System.exit(2);
        } catch (IllegalArgumentException e) {
            System.err.println("Ошибка: " + e.getMessage());
            System.err.println(USAGE);
            System.exit(1);
        }
    }

    public static InputArgs parseCmdArgs(String[] args) {
        String input = null;
        String output = null;
        String row = null;

        for (int i = 0; i < args.length; i++) {
            String arg = args[i];
            if (arg.startsWith("--input-file=")) {
                input = arg.substring("--input-file=".length());
            } else if (arg.startsWith("--output-file=")) {
                output = arg.substring("--output-file=".length());
            } else if (arg.startsWith("--row=")) {
                row = arg.substring("--row=".length());
            } else if (arg.equals("-i")) {
                input = nextValue(args, ++i);
            } else if (arg.equals("-o")) {
                output = nextValue(args, ++i);
            } else if (arg.equals("-r")) {
                row = nextValue(args, ++i);
            } else if (args.length == 3 && !args[0].startsWith("-")) {
                input = args[0];
                output = args[1];
                row = args[2];
                break;
            } else {
                throw new IllegalArgumentException("Неизвестный аргумент: " + arg);
            }
        }

        if (input == null || output == null || row == null) {
            throw new IllegalArgumentException("Не заданы все аргументы");
        }

        InputArgs result = new InputArgs();
        result.inputFile = input;
        result.outputFile = output;
        result.row = Integer.parseInt(row);
        return result;
    }

    private static String nextValue(String[] args, int i) {
        if (i >= args.length) {
            throw new IllegalArgumentException("Нет значения после " + args[i - 1]);
        }
        return args[i];
    }
}
