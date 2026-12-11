package org.yxx;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("x (-1 < x < 1): ");
        double x = Double.parseDouble(in.next());
        System.out.print("n: ");
        int n = in.nextInt();
        System.out.print("e (> 0): ");
        double e = Double.parseDouble(in.next());

        solve(x, n, e);
    }

    static void solve(double x, int n, double e) {
        if (!(Math.abs(x) < 1) || n < 1 || !(e > 0)) {
            System.out.println("Некорректные данные");
            return;
        }

        double sumN = 0;
        double sumE = 0;
        double sumE10 = 0;
        double a = x;

        for (long k = 1; k <= n || Math.abs(a) > e / 10; k++) {
            if (k <= n) {
                sumN += a;
            }
            if (Math.abs(a) > e) {
                sumE += a;
            }
            if (Math.abs(a) > e / 10) {
                sumE10 += a;
            }
            a *= -x * x * (2 * k - 1) / (2 * k + 1);
        }

        System.out.println("1) Сумма n слагаемых: " + sumN);
        System.out.println("2) Сумма слагаемых > e: " + sumE);
        System.out.println("3) Сумма слагаемых > e/10: " + sumE10);
        System.out.println("4) Math.atan(x): " + Math.atan(x));
    }
}
