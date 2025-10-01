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

  
        int a = scanner.nextInt();
        int b = scanner.nextInt();
        scanner.close();

  
        int N = a - b;
        int[] arreglo = new int[N];

        for (int i = 0; i < N; i++) {
            arreglo[i] = b + 1 + i;
        }

  
        int resultado = 1;
        for (int i = 0; i < N; i++) {
            resultado *= arreglo[i];
        }

  
        System.out.println(resultado);
    }
}
