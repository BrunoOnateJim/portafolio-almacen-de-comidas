package io.github.brunoonatejim.modelo;

import java.nio.file.Path;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Menu {
    
    public static void mostrarMenu(ColeccionMeses colMeses, Path ruta){
        Scanner scanner = new Scanner(System.in);
        String opcion = "";
        boolean terminar = false;
        while(!terminar){
            System.out.println("Ingresa una opcion: ");
            System.out.println("C. Registrar comida");
            System.out.println("G. Guardar cambios");
            System.out.println("S. salir");
            opcion = scanner.nextLine();
            switch(opcion.toUpperCase()){
                case "C":
                    registrarComida(colMeses, scanner);
                    break;

                case "G":
                    guardarCambioManual(colMeses, ruta);
                    break;

                case "S":
                    if(!guardarCambioManual(colMeses, ruta)){
                        if(queHacerSiNoSeGuarda(scanner)){
                            terminar = true;
                        }
                    }else{
                        System.out.println("Saliendo...");
                        terminar = true;
                    }
                    break;
                default:
                    System.out.println("Opcion invalida");
            }
        }
        scanner.close();
    }

    public static void registrarComida(ColeccionMeses colMeses, Scanner scanner){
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
        LocalDate fecha = obtenerFecha(scanner);
        Dia dia = colMeses.buscarDia(fecha);
        if(dia == null){
            dia = new Dia(fecha);
            colMeses.agregarDia(dia);
        }
        dia.agregarComida(comida);
        System.out.println("La comida "+comida.getNombre()+" ha sido agregada al dia "+dia.getFecha()+" correctamente");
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

    private static LocalDate obtenerFecha(Scanner scanner){
        boolean fechaCorrecta = false;
        LocalDate fecha = null;
        while(!fechaCorrecta){
            try{
                System.out.println("Ingresa la fecha con formato AAAA-MM-DD ejemplo 2026-12-08");
                String preFech = scanner.nextLine().trim();
                fecha = LocalDate.parse(preFech);
                fechaCorrecta = true;
            }catch(DateTimeParseException e){
                System.out.println("Error el formato debe ser: AAAA-MM-DD ejemplo 2026-12-08");
            }
        }
        return fecha;
    }

    private static boolean guardarCambioManual(ColeccionMeses colMeses, Path ruta){
        try{
            ConectorArchivoConColeccion.guardarColMesesEnCSV(ruta, colMeses);
            System.out.println("Guardado correctamente");
            return true;
        }catch(ErrorDeArchivoException e){
            System.out.println(e.getMessage());
            return false;
        }
    }

    private static boolean queHacerSiNoSeGuarda(Scanner scanner){
        String opcion = "";
        while(!"N".equalsIgnoreCase(opcion)){
            System.out.println("Hubo un error al guardar los datos actuales "+ 
            "\nSalir sin guardar? (S/N)");
            opcion = scanner.nextLine();
            switch (opcion.toUpperCase()) {
                case "S":
                    return true;
            
                case "N":
                    break;

                default:
                    break;
            }
        }
        return false;
    }
    
}
