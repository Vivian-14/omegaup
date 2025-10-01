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

        int N = 9; 
        int[] arreglo = new int[N];

 
        for (int i = 0; i < N; i++) {
            arreglo[i] = scanner.nextInt();
        }
        scanner.close();

    
        int[][] matriz = new int[3][3];
        int idx = 0;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                matriz[i][j] = arreglo[idx++];
            }
        }

        boolean esMagico = true;
        int sumaMagica = 15;


        for (int i = 0; i < 3; i++) {
            int sumaFila = 0;
            for (int j = 0; j < 3; j++) {
                sumaFila += matriz[i][j];
            }
            if (sumaFila != sumaMagica) {
                esMagico = false;
            }
        }


        for (int j = 0; j < 3; j++) {
            int sumaCol = 0;
            for (int i = 0; i < 3; i++) {
                sumaCol += matriz[i][j];
            }
            if (sumaCol != sumaMagica) {
                esMagico = false;
            }
        }


        int diag1 = matriz[0][0] + matriz[1][1] + matriz[2][2];
        int diag2 = matriz[0][2] + matriz[1][1] + matriz[2][0];
        if (diag1 != sumaMagica || diag2 != sumaMagica) {
            esMagico = false;
        }

        if (esMagico) {
            System.out.println("SI");
        } else {
            System.out.println("NO");
        }
    }
}