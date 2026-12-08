package io.github.brunoonatejim.modelo;

import java.util.Scanner;

public class Menu {
    
    public static void mostrarMenu(ColeccionMeses colMeses){
        Scanner scanner = new Scanner(System.in);
        String opcion = "";
        while(!"S".equalsIgnoreCase(opcion)){
            System.out.println("Ingresa una opcion: ");
            System.out.println("H. ver hola");
            System.out.println("S. salir");
            opcion = scanner.nextLine();
            switch(opcion.toUpperCase()){
                case "H":
                    System.out.println("Hola");
                    break;
                case "S":
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opcion invalida");
            }
        }
        scanner.close();
    }
}
