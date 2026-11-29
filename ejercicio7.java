
/**
 * @author Dario Mateo Triviño Ayala
 */
package com.mycompany.tareajava;

import java.util.Scanner;

public class ejercicio7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int numero, cantidad = 0, suma = 0;

        System.out.print("Ingrese un numero: ");
        numero = sc.nextInt();

        while (numero >= 0) {
            if (numero > 0) {
                suma = suma + numero;
                cantidad++;
            }

            System.out.print("Ingrese otro numero: ");
            numero = sc.nextInt();
        }

        System.out.println("Cantidad: " + cantidad);
        System.out.println("Suma total: " + suma);

        sc.close();
    }
}
