package MatrixProcessing;

import java.util.Locale;
import java.util.Scanner;

public class MatrixProcessing {

    
    static {
        Locale.setDefault(Locale.US);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            printMainMenu();
            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> addMatrices(sc);                 // Этап 1
                case 2 -> multiplyByConstant(sc);          // Этап 2
                case 3 -> multiplyMatrices(sc);            // Этап 3
                case 4 -> transposeMenu(sc);               // Этап 4
                case 5 -> calculateDeterminant(sc);        // Этап 5
                case 6 -> inverseMatrix(sc);               // Этап 6
                case 0 -> {
                    return; 
                }
                default -> System.out.println("Unknown option");
            }
        }
    }

    

    private static void printMainMenu() {
        System.out.println("1. Add matrices");
        System.out.println("2. Multiply matrix by a constant");
        System.out.println("3. Multiply matrices");
        System.out.println("4. Transpose matrix");
        System.out.println("5. Calculate a determinant");
        System.out.println("6. Inverse matrix");
        System.out.println("0. Exit");
        System.out.print("Your choice: > ");
    }

    

    private static double[][] readMatrix(Scanner sc, int n, int m) {
        double[][] a = new double[n][m];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                a[i][j] = sc.nextDouble();
            }
        }
        return a;
    }

    private static void printMatrix(double[][] a) {
        for (double[] row : a) {
            for (int j = 0; j < row.length; j++) {
                System.out.print(formatNumber(row[j]));
                if (j + 1 < row.length) {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }

    // Форматирование числа: целые без .00, дробные с 2 знаками
    private static String formatNumber(double x) {
        if (Math.abs(x - Math.round(x)) < 1e-9) {
            return Long.toString(Math.round(x));
        } else {
            String s = String.format(Locale.US, "%.2f", x);
            // убрать лишние нули и точку, если нужно
            s = s.replaceAll("0+$", "").replaceAll("\\.$", "");
            return s;
        }
    }

    // ==== 1. Сложение матриц (этап 1/3) ====================================

    private static void addMatrices(Scanner sc) {
        System.out.print("Enter size of first matrix: > ");
        int n1 = sc.nextInt();
        int m1 = sc.nextInt();
        System.out.println("Enter first matrix:");
        double[][] a = readMatrix(sc, n1, m1);

        System.out.print("Enter size of second matrix: > ");
        int n2 = sc.nextInt();
        int m2 = sc.nextInt();
        System.out.println("Enter second matrix:");
        double[][] b = readMatrix(sc, n2, m2);

        if (n1 != n2 || m1 != m2) {
            System.out.println("The operation cannot be performed.");
            return;
        }

        double[][] c = new double[n1][m1];
        for (int i = 0; i < n1; i++) {
            for (int j = 0; j < m1; j++) {
                c[i][j] = a[i][j] + b[i][j];
            }
        }

        System.out.println("The result is:");
        printMatrix(c);
    }

    // ==== 2. Умножение на константу (этап 2) ===============================

    private static void multiplyByConstant(Scanner sc) {
        System.out.print("Enter size of matrix: > ");
        int n = sc.nextInt();
        int m = sc.nextInt();
        System.out.println("Enter matrix:");
        double[][] a = readMatrix(sc, n, m);

        System.out.print("Enter constant: > ");
        double k = sc.nextDouble();

        double[][] c = new double[n][m];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                c[i][j] = a[i][j] * k;
            }
        }

        System.out.println("The result is:");
        printMatrix(c);
    }

    // ==== 3. Умножение матриц (этап 3) =====================================

    private static void multiplyMatrices(Scanner sc) {
        System.out.print("Enter size of first matrix: > ");
        int n1 = sc.nextInt();
        int m1 = sc.nextInt();
        System.out.println("Enter first matrix:");
        double[][] a = readMatrix(sc, n1, m1);

        System.out.print("Enter size of second matrix: > ");
        int n2 = sc.nextInt();
        int m2 = sc.nextInt();
        System.out.println("Enter second matrix:");
        double[][] b = readMatrix(sc, n2, m2);

        if (m1 != n2) {
            System.out.println("The operation cannot be performed.");
            return;
        }

        double[][] c = new double[n1][m2];
        for (int i = 0; i < n1; i++) {
            for (int j = 0; j < m2; j++) {
                double sum = 0;
                for (int k = 0; k < m1; k++) {
                    sum += a[i][k] * b[k][j];
                }
                c[i][j] = sum;
            }
        }

        System.out.println("The result is:");
        printMatrix(c);
    }

    // ==== 4. Транспонирование (этап 4) =====================================

    private static void transposeMenu(Scanner sc) {
        System.out.println("1. Main diagonal");
        System.out.println("2. Side diagonal");
        System.out.println("3. Vertical line");
        System.out.println("4. Horizontal line ");
        System.out.print("Your choice: > ");
        int choice = sc.nextInt();

        System.out.print("Enter matrix size: > ");
        int n = sc.nextInt();
        int m = sc.nextInt();
        System.out.println("Enter matrix:");
        double[][] a = readMatrix(sc, n, m);

        double[][] res;
        switch (choice) {
            case 1 -> res = transposeMainDiagonal(a);
            case 2 -> res = transposeSideDiagonal(a);
            case 3 -> res = transposeVertical(a);
            case 4 -> res = transposeHorizontal(a);
            default -> {
                System.out.println("Unknown option");
                return;
            }
        }

        System.out.println("The result is:");
        printMatrix(res);
    }

    private static double[][] transposeMainDiagonal(double[][] a) {
        int n = a.length;
        int m = a[0].length;
        double[][] t = new double[m][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                t[j][i] = a[i][j];
            }
        }
        return t;
    }

    private static double[][] transposeSideDiagonal(double[][] a) {
        int n = a.length;
        int m = a[0].length;
        double[][] t = new double[m][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                t[m - 1 - j][n - 1 - i] = a[i][j];
            }
        }
        return t;
    }

    private static double[][] transposeVertical(double[][] a) {
        int n = a.length;
        int m = a[0].length;
        double[][] t = new double[n][m];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                t[i][m - 1 - j] = a[i][j];
            }
        }
        return t;
    }

    private static double[][] transposeHorizontal(double[][] a) {
        int n = a.length;
        int m = a[0].length;
        double[][] t = new double[n][m];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                t[n - 1 - i][j] = a[i][j];
            }
        }
        return t;
    }

    // ==== 5. Определитель (этап 5) =========================================

    private static void calculateDeterminant(Scanner sc) {
        System.out.print("Enter matrix size: > ");
        int n = sc.nextInt();
        int m = sc.nextInt();
        System.out.println("Enter matrix:");
        double[][] a = readMatrix(sc, n, m);

        if (n != m) {
            System.out.println("The operation cannot be performed.");
            return;
        }

        double det = determinant(a);
        System.out.println("The result is:");
        System.out.println(formatNumber(det));
    }

    // Рекурсивное вычисление определителя
    private static double determinant(double[][] a) {
        int n = a.length;
        if (n == 1) {
            return a[0][0];
        }
        if (n == 2) {
            return a[0][0] * a[1][1] - a[0][1] * a[1][0];
        }

        double det = 0;
        for (int j = 0; j < n; j++) {
            det += Math.pow(-1, j) * a[0][j] * determinant(minor(a, 0, j));
        }
        return det;
    }

    private static double[][] minor(double[][] a, int row, int col) {
        int n = a.length;
        double[][] m = new double[n - 1][n - 1];
        int r = 0;
        for (int i = 0; i < n; i++) {
            if (i == row) continue;
            int c = 0;
            for (int j = 0; j < n; j++) {
                if (j == col) continue;
                m[r][c++] = a[i][j];
            }
            r++;
        }
        return m;
    }

    // ==== 6. Обратная матрица (этап 6) =====================================

    private static void inverseMatrix(Scanner sc) {
        System.out.print("Enter matrix size: > ");
        int n = sc.nextInt();
        int m = sc.nextInt();
        System.out.println("Enter matrix:");
        double[][] a = readMatrix(sc, n, m);

        if (n != m) {
            System.out.println("This matrix doesn't have an inverse.");
            return;
        }

        double det = determinant(a);
        if (Math.abs(det) < 1e-9) {
            System.out.println("This matrix doesn't have an inverse.");
            return;
        }

        double[][] inv = inverseByGaussJordan(a);

        System.out.println("The result is:");
        printMatrix(inv);
    }

    // Метод Гаусса-Жордана для поиска обратной матрицы
    private static double[][] inverseByGaussJordan(double[][] a) {
        int n = a.length;
        double[][] aug = new double[n][2 * n];

        // [A | I]
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                aug[i][j] = a[i][j];
            }
            aug[i][n + i] = 1.0;
        }

        // Прямой ход
        for (int col = 0; col < n; col++) {
            // поиск строки с максимальным элементом (для устойчивости)
            int pivot = col;
            for (int i = col + 1; i < n; i++) {
                if (Math.abs(aug[i][col]) > Math.abs(aug[pivot][col])) {
                    pivot = i;
                }
            }
            // поменять строки
            double[] tmp = aug[col];
            aug[col] = aug[pivot];
            aug[pivot] = tmp;

            double pivotVal = aug[col][col];
            // нормируем строку
            for (int j = 0; j < 2 * n; j++) {
                aug[col][j] /= pivotVal;
            }

            // обнуляем остальные строки в этом столбце
            for (int i = 0; i < n; i++) {
                if (i == col) continue;
                double factor = aug[i][col];
                for (int j = 0; j < 2 * n; j++) {
                    aug[i][j] -= factor * aug[col][j];
                }
            }
        }

        // правая половина теперь A^{-1}
        double[][] inv = new double[n][n];
        for (int i = 0; i < n; i++) {
            System.arraycopy(aug[i], n, inv[i], 0, n);
        }
        return inv;
    }
}
