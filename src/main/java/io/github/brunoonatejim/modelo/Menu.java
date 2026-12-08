package io.github.brunoonatejim.modelo;

import java.time.LocalDate;
import java.util.Scanner;

public class Menu {
    
    public static void mostrarMenu(ColeccionMeses colMeses){
        Scanner scanner = new Scanner(System.in);
        String opcion = "";
        while(!"S".equalsIgnoreCase(opcion)){
            System.out.println("Ingresa una opcion: ");
            System.out.println("H. Registrar comida");
            System.out.println("S. salir");
            opcion = scanner.nextLine();
            switch(opcion.toUpperCase()){
                case "H":
                    registrarComida(colMeses, scanner);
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

    public static Comida registrarComida(ColeccionMeses colMeses, Scanner scanner){
        boolean comidaValida = false;
        Comida comida = null;
        while(!comidaValida){
            try{
                System.out.println("Ingrese el nombre de la comida: ");
                String nombre = scanner.nextLine();
                int calorias = obtenerCaloriasValidas(scanner);
                float proteinas = obtenerMacrosValidos(scanner, "proteinas");
                float grasas = obtenerMacrosValidos(scanner, "grasas");
                float carbohidratos = obtenerMacrosValidos(scanner, "carbohidratos");
                comida = new Comida(nombre, calorias,proteinas,grasas,carbohidratos);
                comidaValida = true;
            }catch(IllegalArgumentException e){
                System.out.println(e.getMessage());
            }
        }
        return comida;
    }

    private static int obtenerCaloriasValidas(Scanner scanner){
        boolean datoValido = false;
        int calorias = 0;
        while(!datoValido){
            try{
                System.out.println("Ingrese las calorias: ");
                calorias = Integer.parseInt(scanner.nextLine());
                datoValido = true;   
            }catch(NumberFormatException e){
                System.out.println("Calorias invalida. Por favor, ingrese un numero valido.");
            }
        }
        return calorias;
    }

    private static float obtenerMacrosValidos(Scanner scanner, String tipo){
        boolean datoValido = false;
        float macro = 0;
        while(!datoValido){
            try{
                System.out.println("Ingresa el valor de "+tipo+": ");
                macro = Float.parseFloat(scanner.nextLine());
                datoValido = true;
            }catch(NumberFormatException e){
                System.out.println("Valor de "+tipo+" invalido. Por favor, ingrese un numero valido.");
            }
        }
        return macro;
    }

    private static boolean buscarSiDiaExiste(ColeccionMeses colMeses, LocalDate fecha){
        if(colMeses == null){
            throw new IllegalArgumentException("No se acepta Coleccion De Meses Nulo");
        }
        for(Dia dia: colMeses.obtenerColDias()){
            if(dia.getFecha().isEqual(fecha)){
                return true;
            }
        }
        return false;
    }
}
