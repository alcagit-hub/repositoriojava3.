/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package java8ensayo4;
import java.util.Scanner;
/**
 *
 * @author [Jean Pierre Moreno Fajardo]
 */
public class Java8ensayo4 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
    double area = calcularArea(5.0, 10.0);
        System.out.println("El area del rectangulo es: " + area);
    }

    public static double calcularArea(double base, double altura) {
        return base * altura;
    }
}
