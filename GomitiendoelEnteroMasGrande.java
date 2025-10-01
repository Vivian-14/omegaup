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
        int[] numeros = new int[N];
        
        for (int i = 0; i < N; i++) {
            numeros[i] = scanner.nextInt();
        }
        
 
        int maximo = numeros[0];
        for (int i = 1; i < N; i++) {
            if (numeros[i] > maximo) {
                maximo = numeros[i];
            }
        }
        
     
        int contador = 0;
        for (int i = 0; i < N; i++) {
            if (numeros[i] != maximo) {
                contador++;
            }
        }
        
  
        System.out.print(contador);
        if (contador > 0) {
            System.out.print(" ");
            for (int i = 0; i < N; i++) {
                if (numeros[i] != maximo) {
                    System.out.print(numeros[i] + " ");
                }
            }
        }
        
        System.out.println(); 
        scanner.close();
    }
}