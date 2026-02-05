package com.example;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("¡Programa para convertir a numeros romanos!");

        //Declarar e instanciar el objeto para lectura de variables
        Scanner scanner = new Scanner(System.in);

        //Leer los datos de entrada
        System.out.print("Cual es el numero a convertir?: ");
        int numeroArabigo = scanner.nextInt();

        //procesar la conversion
        //validar el rango de entrada valido
        if (numeroArabigo > 0 && numeroArabigo < 4000) {
            String numeroRomano = "";
                //declarar los arreglos con los digitos romanos y su respectivos valores arabigos
                String[] romanos = {"M", "CM", "D", "CD", "C", "XC", "L", "XL", "X", "IX", "V", "IV", "I"};
                int[] arabigos = {1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1};
            while (numeroArabigo > 0 ){

                int posicion = 0;
                while (numeroArabigo < arabigos[posicion]){
                    posicion++;
            }
                numeroRomano += romanos[posicion];
                numeroArabigo -= arabigos[posicion];
            }
            
            //mostrar el resultado
            System.out.println("El numero romano es: " + numeroRomano);
        } else {
            System.out.println("Error: El numero debe estar entre 1 y 3999.");
        }

    }
}
