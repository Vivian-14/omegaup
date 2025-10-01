package OmegaUp;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author vians
 */
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt(); 

        int[] seq1 = new int[n];
        int[] seq2 = new int[n];

        for (int i = 0; i < n; i++) {
            seq1[i] = sc.nextInt();
        }

     
        for (int i = 0; i < n; i++) {
            seq2[i] = sc.nextInt();
        }

      
        boolean todosMayores = true;
        for (int i = 0; i < n; i++) {
            if (seq1[i] <= seq2[i]) {
                todosMayores = false;
                break;
            }
        }


        System.out.println(todosMayores ? 1 : 0);

        sc.close();
    }
}
