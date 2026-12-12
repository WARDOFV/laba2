package ru.university.lab2.numbers;

public class Task02FloatingPoint {

    public void run() {
        System.out.println(" Задание 2 Вещественная арифметика ");
        testPointOnePlusTwo();
        testLoopSum();
        testCompareWithEps();
        testInfinityAndNan();
        testRounding();
        testFloatVsDouble();
        System.out.println();
    }

    private void testPointOnePlusTwo() {
        double x = 0.1 + 0.2;
        System.out.println("1. 0.1 + 0.2 = " + x);
        // Компьютер хранит числа в двоичной системе. В ней 0.1 и 0.2 — это бесконечные дроби,
        // поэтому они округляются с крошечной погрешностью, которая и вылезает при сложении.
    }

    private void testLoopSum() {
        double sum = 0;
        for (int i = 0; i < 10; i++) {
            sum = sum + 0.1;
        }
        System.out.println("2 Сложили 0.1 десять раз " + sum + ". Равно 1.0? " + (sum == 1.0));
        // Из-за  погрешности получилось 0.999999999......, поэтому даёт false.
    }

    private void testCompareWithEps() {
        double a = 0.1 + 0.2;
        double b = 0.3;
        double eps = 0.00001;
        System.out.println("3 Сравнение 0.1 + 0.2 и 0.3 с точностью " + eps + ": " + isEqual(a, b, eps));
    }

    private boolean isEqual(double a, double b, double eps) {
        // Если разница между числами по модулю меньше заданной погрешности, считаем их равными
        return Math.abs(a - b) < eps;
    }

    private void testInfinityAndNan() {
        double inf = 1.0 / 0.0;
        double negInf = -1.0 / 0.0;
        double nan = 0.0 / 0.0;
        System.out.println("4 Особые значения:");
        System.out.println("   1.0 / 0.0  = " + inf);
        System.out.println("   -1.0 / 0.0 = " + negInf);
        System.out.println("   0.0 / 0.0  = " + nan);
        System.out.println("   NaN == NaN -> " + (nan == nan) + ", NaN != NaN -> " + (nan != nan));
        // По правилам математики в Java NaN (не число) не равно даже самому себе.
    }

    private void testRounding() {
        double a = 2.7;
        double b = -2.7;
        System.out.println("5 Округление для " + a + " и " + b + ":");
        System.out.println("   (int):      " + (int) a + " и " + (int) b);
        System.out.println("   Math.round: " + Math.round(a) + " и " + Math.round(b));
        System.out.println("   Math.floor: " + Math.floor(a) + " и " + Math.floor(b));
        System.out.println("   Math.ceil:  " + Math.ceil(a) + " и " + Math.ceil(b));
    }

    private void testFloatVsDouble() {
        float f = 1.0f / 3.0f;
        double d = 1.0 / 3.0;
        System.out.println("6 Деление 1 на 3");
        System.out.println("   float  = " + f + " (точность около 7 знаков)");
        System.out.println("   double = " + d + " (точность около 15 знаков)");
    }
}
