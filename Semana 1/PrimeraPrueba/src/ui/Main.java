package ui;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {

    /* Creación de un objeto  de la clase estándard BufferedReader para la lectura desde el teclado
       El objeto es construido utilizando una instancia de la clase estandárd InputStreamReader */
    public static BufferedReader entrada = new BufferedReader (new InputStreamReader(System.in));

    public static void main(String[] args) throws IOException {

        // nombre = input("Ingrese su nombre: ") [Python]

        System.out.print("Ingrese su nombre: ");
        String nombre = entrada.readLine();

        System.out.println("\nEste es mi primer programa en Java :D");
        System.out.println("Mi nombre es " + nombre + ".");

        //Tipos de datos primitivos en Java

        /* Números enteros
           byte (1 byte) -> 2^8 posibles valores -> posibles valores 256 -> [-128, 127]
           short (2 bytes)
           int (4 bytes)
           long (8 bytes)
         */

        byte numero1 = 127;
    }
}