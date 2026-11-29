
/**
 * @author Dario Mateo Triviño Ayala
 */
package com.mycompany.tareajava;

import java.util.Scanner;

public class ejercicio9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int numero, i;

        System.out.print("Ingrese un numero: ");
        numero = sc.nextInt();

        for (i = 1; i <= 12; i++) {
            System.out.println(numero + " x " + i + " = " + (numero * i));
        }

        sc.close();
    }
}
