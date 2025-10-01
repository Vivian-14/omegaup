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

  
    static long[][] multiplicar(long[][] A, long[][] B) {
        long[][] C = new long[2][2];
        C[0][0] = (A[0][0] * B[0][0] + A[0][1] * B[1][0]) % 2017;
        C[0][1] = (A[0][0] * B[0][1] + A[0][1] * B[1][1]) % 2017;
        C[1][0] = (A[1][0] * B[0][0] + A[1][1] * B[1][0]) % 2017;
        C[1][1] = (A[1][0] * B[0][1] + A[1][1] * B[1][1]) % 2017;
        return C;
    }


    static long[][] potencia(long[][] base, long exp) {
        long[][] resultado = { {1, 0}, {0, 1} }; 
        while (exp > 0) {
            if ((exp & 1) == 1) {
                resultado = multiplicar(resultado, base);
            }
            base = multiplicar(base, base);
            exp >>= 1;
        }
        return resultado;
    }

    static long fibonacci(long n) {
        if (n == 1 || n == 2) return 1;
        long[][] F = { {1, 1}, {1, 0} };
        long[][] Fn = potencia(F, n - 1);
        return Fn[0][0] % 2017;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        long n = scanner.nextLong();
        System.out.println(fibonacci(n));
        scanner.close();
    }
}
