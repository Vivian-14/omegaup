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

        int[][] matriz = new int[3][3];
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                matriz[i][j] = scanner.nextInt();
            }
        }

        boolean iguales = true;
        for (int i = 0; i < 3; i++) {
            if (matriz[i][i] != matriz[i][2 - i]) {
                iguales = false;
                break;
            }
        }

        if (iguales) {
            System.out.println("Tesoro encontrado");
        } else {
            System.out.println("Sigue buscando");
        }

        scanner.close();
    }
}