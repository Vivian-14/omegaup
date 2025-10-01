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

     
        int N = 3;
        char[][] tablero = new char[N][N];

    
        for (int i = 0; i < N; i++) {
            String linea = scanner.next();
            for (int j = 0; j < N; j++) {
                tablero[i][j] = linea.charAt(j);
            }
        }


        String resultado = verificarGanador(tablero);

        System.out.println(resultado);

        scanner.close();
    }

    public static String verificarGanador(char[][] t) {

        for (int i = 0; i < 3; i++) {
            
            if (t[i][0] == t[i][1] && t[i][1] == t[i][2]) {
                if (t[i][0] == 'x') return "Roots!:D";
                if (t[i][0] == 'o') return "Velafloow 8)";
            }
          
            if (t[0][i] == t[1][i] && t[1][i] == t[2][i]) {
                if (t[0][i] == 'x') return "Roots!:D";
                if (t[0][i] == 'o') return "Velafloow 8)";
            }
        }

        if (t[0][0] == t[1][1] && t[1][1] == t[2][2]) {
            if (t[0][0] == 'x') return "Roots!:D";
            if (t[0][0] == 'o') return "Velafloow 8)";
        }
        if (t[0][2] == t[1][1] && t[1][1] == t[2][0]) {
            if (t[0][2] == 'x') return "Roots!:D";
            if (t[0][2] == 'o') return "Velafloow 8)";
        }


        return "Bailo Verta :S";
    }
}
