/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package java3ensayo4;
import java.util.Scanner;
/**
 *
 * @author [Jean Pierre Moreno Fajardo]
 */
public class Java3ensayo4 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
    Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese su nombre: ");
        String nom = sc.nextLine();
        saludar(nom); // Envío del argumento al método
    }

    public static void saludar(String nombre) {
        System.out.println("Bienvenido " + nombre + ".");
    }
    
}
