/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package OmegaUp;

/**
 *
 * @author vians
 */
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int N = scanner.nextInt();

        int[] A = new int[N];
        for (int i = 0; i < N; i++) {
            A[i] = scanner.nextInt();
        }

     
        int[][] pares = new int[N][2];
        for (int i = 0; i < N; i++) {
            pares[i][0] = A[i]; 
            pares[i][1] = i;    
        }

     
        Arrays.sort(pares, (x, y) -> Integer.compare(x[0], y[0]));

   
        int medianaPos = N / 2;
        int medianaValor = pares[medianaPos][0];
        int medianaIndice = pares[medianaPos][1];

 
        System.out.println(medianaValor + " " + medianaIndice);

        scanner.close();
    }
}