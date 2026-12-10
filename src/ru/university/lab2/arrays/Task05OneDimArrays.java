package ru.university.lab2.arrays;

import java.util.Arrays;
import java.util.Random;

public class Task05OneDimArrays {

    public void run() {
        System.out.println("Задание5 Одномерные массивы");
        int[] arr = fillRandom(8);
        findMinMaxAvg(arr);
        sortAndPrint(arr);
        testArrayEquals();
        System.out.println();
    }

    private int[] fillRandom(int size) {
        Random rand = new Random();
        int[] arr = new int[size];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = rand.nextInt(100); // Случайные числа от 0 до 99
        }
        System.out.print("1 Массив");
        printArray(arr);
        return arr;
    }

    private void findMinMaxAvg(int[] arr) {
        int min = arr[0];
        int max = arr[0];
        int sum = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < min) {
                min = arr[i];
            }
            if (arr[i] > max) {
                max = arr[i];
            }
            sum = sum + arr[i];
        }

        double avg = (double) sum / arr.length;
        System.out.println("2 Мин = " + min + ", Макс = " + max + ", Среднее = " + avg);
    }

    private void sortAndPrint(int[] arr) {
        System.out.print("3 До сортировки ");
        printArray(arr);

        // сортировка черзе пузырь
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }

        System.out.print("  После сортировки: ");
        printArray(arr);
    }

    private void testArrayEquals() {
        int[] a = {1, 2, 3};
        int[] b = {1, 2, 3};
        System.out.println("4. Сравнение массивов a = {1,2,3} и b = {1,2,3}:");
        System.out.println("   a == b:               " + (a == b) + " сравниваются ссылки в памяти");
        System.out.println("   a.equals(b):          " + a.equals(b) + "equals у массивов жто - ==)");
        System.out.println("   Arrays.equals(a, b):  " + Arrays.equals(a, b) + "сравниваются элементы внутри");
    }

    private void printArray(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i < arr.length - 1) {
                System.out.print(", ");
            }
        }
    }
}
