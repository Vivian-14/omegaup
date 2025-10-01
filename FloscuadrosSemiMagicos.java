/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package OmegaUp;

/**
 *
 * @author vians
 */
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int N = scanner.nextInt(); 
        int[][] matriz = new int[N][N];


        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                matriz[i][j] = scanner.nextInt();
            }
        }

        int resultado = esSemiMagico(matriz, N);
        System.out.println(resultado);

        scanner.close();
    }

    public static int esSemiMagico(int[][] m, int N) {
  
        int sumaObjetivo = 0;
        for (int j = 0; j < N; j++) {
            sumaObjetivo += m[0][j];
        }

        for (int i = 0; i < N; i++) {
            int sumaFila = 0;
            for (int j = 0; j < N; j++) {
                sumaFila += m[i][j];
            }
            if (sumaFila != sumaObjetivo) return 0;
        }

 
        for (int j = 0; j < N; j++) {
            int sumaCol = 0;
            for (int i = 0; i < N; i++) {
                sumaCol += m[i][j];
            }
            if (sumaCol != sumaObjetivo) return 0;
        }

  
        int sumaDiag1 = 0;
        for (int i = 0; i < N; i++) {
            sumaDiag1 += m[i][i];
        }
        if (sumaDiag1 != sumaObjetivo) return 0;

  
        int sumaDiag2 = 0;
        for (int i = 0; i < N; i++) {
            sumaDiag2 += m[i][N - 1 - i];
        }
        if (sumaDiag2 != sumaObjetivo) return 0;

        return 1;
    }
}
