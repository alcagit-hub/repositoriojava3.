/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package java6ensayo4;
import java.util.Scanner;
/**
 *
 * @author [Jean Pierre Moreno Fajardo]
 */
public class Java6ensayo4 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
    int aleatorio = obtenerNumero();
        System.out.println("El numero aleatorio generado es: " + aleatorio);
    }

    public static int obtenerNumero() {
        // Genera un número entre 1 y 100
        return (int) (Math.random() * 100) + 1;
    }
    
}
