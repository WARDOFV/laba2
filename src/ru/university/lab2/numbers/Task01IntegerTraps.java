package ru.university.lab2.numbers;

public class Task01IntegerTraps {

    public void run() {
        System.out.println(" Задание 1 Целочисленные ловушки ");
        printMinMax();
        testOverflow();
        testIntVsLongMultiply();
        testDivisionAndMod();
        testLongToInt();
        testCharMath();
        testSafeAdd();
        System.out.println();
    }

    private void printMinMax() {
        System.out.println("1. Диапазоны типов");
        System.out.println("byte  от " + Byte.MIN_VALUE + " до " + Byte.MAX_VALUE);
        System.out.println("short от " + Short.MIN_VALUE + " до " + Short.MAX_VALUE);
        System.out.println("int   от " + Integer.MIN_VALUE + " до " + Integer.MAX_VALUE);
        System.out.println("long  от " + Long.MIN_VALUE + " до " + Long.MAX_VALUE);
        // Отрицательная граница на 1 больше положительной, потому что 0 занимает одно положительное место.
    }

    private void testOverflow() {
        int max = Integer.MAX_VALUE;
        int res = max + 1;
        System.out.println("2 Integer.MAX_VALUE + 1  " + res);
        // Когда число доходит до максимума, оно перескакивает на самое маленькое отрицательное значение (как счётчик пробега по кругу).
    }

    private void testIntVsLongMultiply() {
        int resInt = Integer.MAX_VALUE * 2;
        long resLong = (long) Integer.MAX_VALUE * 2;
        System.out.println("3 Умножение на 2 в int  " + resInt + ", в long  " + resLong);
        // В первом случае оба числа int, поэтому умножение происходит в int и переполняется.
        // Во втором мы заранее перевели одно число в long, поэтому места хватило.
    }

    private void testDivisionAndMod() {
        System.out.println("4. Деление и остаток:");
        System.out.println("5 / 2  = " + (5 / 2));
        System.out.println("-5 / 2 = " + (-5 / 2));
        System.out.println("5 % 2  = " + (5 % 2));
        System.out.println("-5 % 2 = " + (-5 % 2));
        // При делении целых чисел дробная часть просто отбрасывается.
        // Знак остатка (%) всегда такой же, как у первого числа (делимого).
    }

    private void testLongToInt() {
        long big = 3_000_000_000L; // Больше чем Integer.MAX_VALUE
        int small = (int) big;
        System.out.println("5. Приведение long " + big + " к int " + small);
        // У long 64 бита, а у int 32. Лишние старшие биты просто обрезались, и число сломалось.
    }

    private void testCharMath() {
        char letter = 'A';
        char next = (char) (letter + 1);
        char a = '1';
        char b = '2';
        int sumInt = a + b;
        char sumChar = (char) (a + b);
        System.out.println("6. Буква после A -> " + next);
        System.out.println("   1 + 2 как число = " + sumInt + ", как символ = " + sumChar);
        // Внутри char хранится обычный числовой код символа из таблицы Unicode.
        // При сложении символов складываются их коды ('1' это 49, '2' это 50, в сумме 99 -> 'c').
    }

    private void testSafeAdd() {
        System.out.println("7. Проверка переполнения при сложении:");
        System.out.println("   2000000000 + 1000000000 -> переполнение? " + isOverflow(2_000_000_000, 1_000_000_000));
        System.out.println("   100 + 200 -> переполнение? " + isOverflow(100, 200));
    }

    private boolean isOverflow(int a, int b) {
        // Складываем в типе long, где места точно хватит, и проверяем, не вылезли ли за границы int
        long sum = (long) a + (long) b;
        if (sum > Integer.MAX_VALUE || sum < Integer.MIN_VALUE) {
            return true;
        }
        return false;
    }
}
