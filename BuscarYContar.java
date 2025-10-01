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

        int[] arreglo = new int[N];
        for (int i = 0; i < N; i++) {
            arreglo[i] = scanner.nextInt();
        }

        int B = scanner.nextInt();
        int contador = 0;
        for (int i = 0; i < N; i++) {
            if (arreglo[i] == B) {
                contador++;
            }
        }

        System.out.println(contador);

        scanner.close();
    }
}
