package hu.bme.matrix;

import java.util.Scanner;  // Kell a billentyűzetről való beolvasáshoz

public class Main {

    // Ez a program belépési pontja
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Scanner létrehozása a beolvasáshoz

        // 1. Bekérjük a mátrix méretét a felhasználótól
        System.out.print("Add meg a mátrix méretét (n x n): ");
        int n = scanner.nextInt(); // például ha 2-t ír be, akkor 2x2-es mátrix lesz

        // 2. Létrehozzuk a mátrixot
        int[][] matrix = new int[n][n];

        // 3. Feltöltjük a mátrixot a felhasználó által megadott számokkal
        System.out.println("Add meg a mátrix elemeit:");
        for (int i = 0; i < n; i++) {        // sorok
            for (int j = 0; j < n; j++) {    // oszlopok
                System.out.print("Elem [" + i + "][" + j + "]: ");
                matrix[i][j] = scanner.nextInt();
            }
        }

        // 4. Kiírjuk a mátrixot
        System.out.println("\nA mátrix:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println(); // sor végén sortörés
        }

        // 5. Kiszámoljuk a főátló összegét
        int diagonalSum = 0;
        for (int i = 0; i < n; i++) {
            diagonalSum += matrix[i][i];
        }

        // 6. Kiírjuk az eredményt
        System.out.println("A főátló összege: " + diagonalSum);

        // Scanner bezárása
        scanner.close();
    }
}
