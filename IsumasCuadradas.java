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

    static int N, K;
    static int[][][] dp;


    static int contar(int resto, int k, int minimo) {
        if (k == 0) {
            return (resto == 0) ? 1 : 0;
        }
        if (resto < 0) return 0;

        if (dp[resto][k][minimo] != -1) return dp[resto][k][minimo];

        int formas = 0;
        for (int i = minimo; i * i <= resto; i++) {
            formas += contar(resto - i * i, k - 1, i);
        }

        dp[resto][k][minimo] = formas;
        return formas;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        N = scanner.nextInt();
        K = scanner.nextInt();
        scanner.close();

        dp = new int[N + 1][K + 1][101]; 
        for (int i = 0; i <= N; i++) {
            for (int j = 0; j <= K; j++) {
                for (int m = 0; m < 101; m++) {
                    dp[i][j][m] = -1;
                }
            }
        }

        int resultado = contar(N, K, 1);
        System.out.println(resultado);
    }
}
