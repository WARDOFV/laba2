package ru.university.lab2.numbers;

public class Task03BitwiseOps {

    public void run() {
        System.out.println(" Задание 3 Побитовые операции ");
        testOperators();
        testNegativeShifts();
        testBitFunctions();
        testXorSwap();
        System.out.println();
    }

    private void testOperators() {
        int a = 12; // 1100 в двоичной
        int b = 10; // 1010 в двоичной
        System.out.println("1 Операции над a = 12 (1100) и b = 10 (1010)");
        System.out.println("   a & b   = " + (a & b));
        System.out.println("   a | b   = " + (a | b));
        System.out.println("   a ^ b   = " + (a ^ b));
        System.out.println("   ~a      = " + (~a));
        System.out.println("   a << 1  = " + (a << 1));
        System.out.println("   a >> 1  = " + (a >> 1));
        System.out.println("   a >>> 1 = " + (a >>> 1));
    }

    private void testNegativeShifts() {
        int neg = -8;
        System.out.println("2 Сдвиг отрицательного числа -8");
        System.out.println("   -8 >> 1  = " + (neg >> 1));
        System.out.println("   -8 >>> 1 = " + (neg >>> 1));
        // Оператор >> сохраняет знак числа (слева дописываются единицы, число остаётся отрицательным).
        // Оператор >>> всегда дописывает слева нули, поэтому знак теряется и число становится огромным положительным.
    }

    private void testBitFunctions() {
        int num1 = 16;
        int num2 = 7;
        System.out.println("3 Побитовые проверки");
        System.out.println("   16 чётное? " + isEven(num1) + ", 7 чётное? " + isEven(num2));
        System.out.println("   16 степень двойки? " + isPowerOfTwo(num1) + ", 7 степень двойки? " + isPowerOfTwo(num2));
        System.out.println("   Количество единиц в двоичной записи 7 " + countOnes(num2));
    }

    private boolean isEven(int n) {
        // У чётных чисел последний бит всегда равен 0
        return (n & 1) == 0;
    }

    private boolean isPowerOfTwo(int n) {
        // У степени двойки в двоичной записи только одна единица (например, 1000).
        // Если вычесть 1, получится 0111. Побитовое И даст 0.
        return n > 0 && (n & (n - 1)) == 0;
    }

    private int countOnes(int n) {
        int count = 0;
        while (n != 0) {
            if ((n & 1) == 1) {
                count++;
            }
            n = n >>> 1; // Сдвигаем число вправо, чтобы проверить следующий бит
        }
        return count;
    }

    private void testXorSwap() {
        int a = 5;
        int b = 9;
        System.out.println("4. Обмен значений через ^: было a = " + a + ", b = " + b);
        a = a ^ b;
        b = a ^ b;
        a = a ^ b;
        System.out.println("   Стало a = " + a + ", b = " + b);
    }
}
