/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package java4ensayo4;
import java.util.Scanner;
/**
 *
 * @author [Jean Pierre Moreno Fajardo]
 */
public class Java4ensayo4 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
 mostrarDatos("Carlos", 20);
    }

    public static void mostrarDatos(String nombre, int edad) {
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        if (edad >= 18) {
            System.out.println("Estado: Es mayor de edad.");
        } else {
            System.out.println("Estado: Es menor de edad.");
        }
    }
}