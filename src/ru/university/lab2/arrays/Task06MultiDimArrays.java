package ru.university.lab2.arrays;

import java.util.Random;

public class Task06MultiDimArrays {

    public void run() {
        System.out.println("Задание 6 Многомерные массивы");
        int[][] m1 = createMatrix(2, 3);
        System.out.println("1 Матрица A (2x3)");
        printMatrix(m1);

        int[][] transposed = transpose(m1);
        System.out.println("2 Транспонированная матрица (3x2)");
        printMatrix(transposed);

        int[][] m2 = createMatrix(3, 2);
        System.out.println("3 Матрица B (3x2)");
        printMatrix(m2);

        System.out.println("   Результат умножения A * B");
        int[][] product = multiply(m1, m2);
        if (product != null) {
            printMatrix(product);
        }

        System.out.println("   Пробуем умножить несовместимые матрицы A (2x3) * A (2x3)");
        multiply(m1, m1);
        System.out.println();
    }

    private int[][] createMatrix(int rows, int cols) {
        Random rand = new Random();
        int[][] matrix = new int[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                matrix[i][j] = rand.nextInt(10) + 1;
            }
        }
        return matrix;
    }

    private void printMatrix(int[][] matrix) {
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j] + "\t");
            }
            System.out.println();
        }
    }

    private int[][] transpose(int[][] matrix) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        int[][] res = new int[cols][rows];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                res[j][i] = matrix[i][j];
            }
        }
        return res;
    }

    private int[][] multiply(int[][] a, int[][] b) {
        int rowsA = a.length;
        int colsA = a[0].length;
        int rowsB = b.length;
        int colsB = b[0].length;

        if (colsA != rowsB) {
            System.out.println("   Нельзя умножитьстолбцов в  (" + colsA + ") не столько же, сколько строк в (" + rowsB + ")");
            return null;
        }

        int[][] res = new int[rowsA][colsB];
        for (int i = 0; i < rowsA; i++) {
            for (int j = 0; j < colsB; j++) {
                for (int k = 0; k < colsA; k++) {
                    res[i][j] = res[i][j] + a[i][k] * b[k][j];
                }
            }
        }
        return res;
    }
}
