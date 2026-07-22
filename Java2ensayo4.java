/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package java2ensayo4;
import java.util.Scanner;
/**
 *
 * @author [Jean Pierre Moreno Fajardo]
 */
public class Java2ensayo4 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       mostrarPares();
    }

    public static void mostrarPares() {
        System.out.println("Numeros pares del 2 al 100:");
        for (int i = 2; i <= 100; i += 2) {
            System.out.print(i + " ");
        }
        System.out.println();
    }
}