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

        String palabra = scanner.nextLine();

    
        char[] letras = palabra.toCharArray();
        Arrays.sort(letras);


        StringBuilder resultado = new StringBuilder();
        int contador = 1;

        for (int i = 1; i <= letras.length; i++) {
            if (i < letras.length && letras[i] == letras[i - 1]) {
                contador++;
            } else {
                resultado.append(contador).append(letras[i - 1]);
                contador = 1;
            }
        }


        System.out.println(resultado.toString());

        scanner.close();
    }
}