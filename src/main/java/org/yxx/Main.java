package org.yxx;

import java.util.ArrayList;
import java.util.List;

public class Main {

    static void main() {
        List<Integer> list = new ArrayList<>(
                List.of(4, 7, 1, 3, 5, 6, 5, 2, 10, 7)
        );

        sort(list, 1, 4);

        System.out.println(list);
    }

    public static void sort(List<Integer> list, int index1, int index2) {
        if (list == null || list.isEmpty()) {
            return;
        }

        int start = Math.max(0, Math.min(index1, list.size() - 1));
        int end = Math.max(0, Math.min(index2, list.size() - 1));

        boolean ascending = start < end;

        int left = Math.min(start, end);
        int right = Math.max(start, end);

        for (int i = right; i > left; i--) {
            for (int j = left; j < i; j++) {
                boolean needSwap = ascending ? list.get(j) > list.get(j + 1) : list.get(j) < list.get(j + 1);

                if (needSwap) {
                    int temp = list.get(j);
                    list.set(j, list.get(j + 1));
                    list.set(j + 1, temp);
                }
            }
        }
    }
}
