package io.github.brunoonatejim;

import java.nio.file.Path;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeParseException;
import java.time.format.TextStyle;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

import io.github.brunoonatejim.modelo.Buscador;
import io.github.brunoonatejim.modelo.Buscador.AscendenteDescendente;
import io.github.brunoonatejim.modelo.Buscador.CriterioBusqueda;
import io.github.brunoonatejim.modelo.ColeccionMeses;
import io.github.brunoonatejim.modelo.Comida;
import io.github.brunoonatejim.modelo.ConectorArchivoConColeccion;
import io.github.brunoonatejim.modelo.CriterioSuma;
import io.github.brunoonatejim.modelo.Dia;
import io.github.brunoonatejim.modelo.ErrorDeArchivoException;
import io.github.brunoonatejim.modelo.Mes;
import io.github.brunoonatejim.modelo.MesInexistenteException;
import io.github.brunoonatejim.modelo.Semana;

public class Menu {
    
    public static void mostrarMenu(ColeccionMeses colMeses, Path ruta){
        Scanner scanner = new Scanner(System.in);
        String opcion = "";
        boolean terminar = false;
        while(!terminar){
            System.out.println("- ".repeat(30));
            System.out.println();                    
            System.out.println("Ingresa una opcion: ");
            System.out.println("C. Registrar comida");
            System.out.println("G. Guardar cambios");
            System.out.println("R. Ver registro (Comidas/Dias/Semanas/Meses)");
            System.out.println("B. Buscar Comidas");
            System.out.println("S. salir");                    
            System.out.println();
             System.out.println("- ".repeat(30));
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

                case "B":
                    subMenuBuscar(scanner, colMeses);
                    break;

                case "R":
                    subMenuRegistro(scanner, colMeses);
                    break;

                default:
                    System.out.println("Opcion invalida");
                    break;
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

    public static void subMenuRegistro(Scanner scanner, ColeccionMeses colMeses){
        String opcion = "";
        boolean enBucle = true;
        while(enBucle){
            System.out.println("- ".repeat(30));
            System.out.println();                    
            System.out.println("Que parte de tu registro quieres ver");
            System.out.println("C. Comidas");
            System.out.println("D. Dias");
            System.out.println("S. Semanas");
            System.out.println("M. Meses");
            System.out.println("V. Volver al menu principal");
            System.out.println();
            System.out.println("- ".repeat(30));
            opcion = scanner.nextLine();
            switch (opcion.toUpperCase()) {
                case "C":
                    subMenuVerComidas(scanner, colMeses);
                    break;

                case "D":
                    List<Dia> colDias = colMeses.obtenerColDias();
                    subMenuVerDias(scanner, colDias);
                    break;

                case "S":
                    List<Semana> colSemanas = new ArrayList<>(colMeses.obtenerSemanasUnicas().values());
                    subMenuVerSemanas(scanner, colSemanas);
                    break;

                case "M":
                    subMenuVerMeses(scanner, colMeses);
                    break;

                case "V":
                    enBucle = false;
                    break;
            
                default:
                    System.out.println("Opcion invalida");
                    break;
            }
        }
    }

    private static void imprimirComida(Comida comida){
        System.out.println("- ".repeat(30));
        System.out.println();                    
         
        System.out.println(comida.getNombre()+
        "\nCalorias: "+comida.getCalorias()+
        "\nProteinas: "+comida.getProteinas()+
        "\nGrasas: "+comida.getGrasas()+
        "\nCarbohidratos: "+comida.getCarbohidratos());

        System.out.println();                    
        System.out.println("- ".repeat(30));          
    }

    private static void imprimirListaComidaOrdenada(List<Comida> colComidas, AscendenteDescendente tipo, CriterioBusqueda criterio){
        for(Comida comida: Buscador.ordenarPorCriterio(colComidas, tipo, criterio)){
                        imprimirComida(comida);
                    }
    }

    public static void subMenuVerComidas(Scanner scanner, ColeccionMeses colMeses){
        String opcion;
        boolean enBucle = true;
        while(enBucle){
            List<Comida> colComidas = colMeses.obtenerColComidas();

            if(colComidas.size() == 0){
            System.out.println("No se encuentra ninguna comida registrada por el momento");
            }else{
                for(Comida comida: colComidas){
                    imprimirComida(comida);
                }
            }
            System.out.println("- ".repeat(30));
            System.out.println();                    
            System.out.println("Como quieres ordenar tus comidas");
            System.out.println("A. De menor a mayor");
            System.out.println("Z. De mayor a menor");
            System.out.println("R. Regresar");                   
            System.out.println(); 
            System.out.println("- ".repeat(30));
            
            opcion = scanner.nextLine();
            CriterioBusqueda criterio;
            switch (opcion.toUpperCase()) {
                case "A":
                    criterio = saberPorCriterioQueOrdenar(scanner);
                    imprimirListaComidaOrdenada(colComidas, AscendenteDescendente.ASCENDENTE, criterio);
                    enBucle = false;
                    break;
                
                case "Z":
                    criterio = saberPorCriterioQueOrdenar(scanner);
                    imprimirListaComidaOrdenada(colComidas, AscendenteDescendente.DESCENDENTE, criterio);
                    enBucle = false;
                    break;

                case "R":
                    enBucle = false;
                    break;

                default:
                    System.out.println("Opcion invalida");
                    break;
            }
        }
    }

    public static CriterioBusqueda saberPorCriterioQueOrdenar(Scanner scanner){
        String opcion = "";
        while(true){
            System.out.println("- ".repeat(30));
            System.out.println();                    
            System.out.println("Por que tipo quieres ordenar tus comidas");
            System.out.println("K. Calorias");
            System.out.println("P. Proteinas");
            System.out.println("G. Grasas");
            System.out.println("C. Carbohidratos");                    
            System.out.println();
            System.out.println("- ".repeat(30));
            
            opcion = scanner.nextLine();
            switch (opcion.toUpperCase()) {
                case "K":
                    return CriterioBusqueda.CALORIAS;
            
                case "P":
                    return CriterioBusqueda.PROTEINAS;

                case "G":
                    return CriterioBusqueda.GRASAS;

                case "C":
                    return CriterioBusqueda.CARBOHIDRATOS;
                default:
                    System.out.println("opcion no valida");
                    break;
            }
        }
    }
    
    private static void imprimirDia(Dia dia){
        Locale espaniol = Locale.forLanguageTag("es-MX");
        String nombreDia = dia.getFecha().getDayOfWeek().getDisplayName(TextStyle.FULL, espaniol);
        System.out.println("- ".repeat(30));
        System.out.println();                    
        System.out.println(nombreDia.substring(0,1).toUpperCase()+nombreDia.substring(1)+" "+dia.getFecha());
        System.out.println("Calorias totales: "+dia.calcularCaloriasTotales()+"  Proteinas Totales: "+dia.contarMacros(CriterioSuma.PROTEINAS)+
        "\nGrasas Totales: "+dia.contarMacros(CriterioSuma.GRASAS)+"  Carbohidratos Totales: "+dia.contarMacros(CriterioSuma.CARBOHIDRATOS));
        System.out.println();
        System.out.println("- ".repeat(30)); 
    }

    public static void subMenuVerDias(Scanner scanner, List<Dia> colDias){
            if(colDias.size() == 0){
                System.out.println("No se encuentra ningun dia registrado");
                return;
            }else{
                for(Dia dia: colDias){
                    imprimirDia(dia);
                }
            }
        String opcion;
        boolean enBucle = true;
        
        while(enBucle){
            System.out.println("- ".repeat(30));
            System.out.println();   
            System.out.println("Escribe la fecha del dia al que quieras acceder ejemplo 2026-08-01");  
            System.out.println("S. Salir");         
            System.out.println();
            System.out.println("- ".repeat(30));
            opcion = scanner.nextLine().trim();
            LocalDate fecha;
            switch (opcion) {
                case "S","s":
                    enBucle = false;
                    break;
            
                default:
                    try{
                        fecha = LocalDate.parse(opcion); 
                    }catch(DateTimeParseException e){
                        System.out.println("Error el formato debe ser: AAAA-MM-DD ejemplo 2026-12-08");
                        continue;
                    }
                    Dia dia = Buscador.buscarDiaPorFecha(colDias, fecha);
                        if(dia == null){
                            System.out.println("Dia no encontrado verifica la fecha");
                        }else{
                            List<Comida> colComidas = dia.getComidas();
                            imprimirDia(dia);
                            if(colComidas.size() == 0){
                                System.out.println("Este dia no tiene comidas");
                            }else{
                                for(Comida comida: colComidas){
                                    imprimirComida(comida);
                                } 
                            }
                        }
                    break;
            }
        }
    }

    private static void imprimirSemana(Semana semana){   
        System.out.println("- ".repeat(30));
        System.out.println(); 
        System.out.println("Semana del "+semana.getFechaInicial()+" al "+semana.getFechaInicial().plusDays(6));
        System.out.println("Calorias totales: "+semana.calcularCaloriasTotales()+"  Proteinas Totales: "+semana.contarMacros(CriterioSuma.PROTEINAS)+
        "\nGrasas Totales: "+semana.contarMacros(CriterioSuma.GRASAS)+"  Carbohidratos Totales: "+semana.contarMacros(CriterioSuma.CARBOHIDRATOS));
        System.out.println();
        System.out.println("- ".repeat(30)); 
    }

    public static void subMenuVerSemanas(Scanner scanner, List<Semana> semUnicas){
        if(semUnicas.size() == 0){
            System.out.println("No se encontraron semanas registradas");
            return;
        }else{
            for(Semana semana: semUnicas){
                imprimirSemana(semana);
            }
        }
        String opcion;
        boolean enBucle = true;
        while(enBucle){
            System.out.println("- ".repeat(30));
            System.out.println();   
            System.out.println("Escribe la fecha de cualquier dia que este dentro de la semana a la que quieras acceder ejemplo 2026-08-01");  
            System.out.println("M. volver a mostrar todas las semanas"); 
            System.out.println("S. Salir");           
            System.out.println();
            System.out.println("- ".repeat(30));
            opcion = scanner.nextLine().trim();
            LocalDate fecha;
            LocalDate fechaLunes;
            switch (opcion) {
                case "S","s":
                    enBucle = false;
                    break;

                case "M", "m":
                    for(Semana semana: semUnicas){
                        imprimirSemana(semana);
                    }
                    break;

                default:
                    try{
                        fecha = LocalDate.parse(opcion);
                        fechaLunes = fecha.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY));
                    }catch(DateTimeParseException e){
                        System.out.println("Error el formato debe ser: AAAA-MM-DD ejemplo 2026-12-08");
                        continue;
                    }
                    Semana semanaBuscada = Buscador.buscarSemanaPorFechaDelLunes(semUnicas, fechaLunes);
                    if(semanaBuscada == null){
                        System.out.println("No se encontro la semana, verifica la fecha");
                    }else{
                        List<Dia> colDias = semanaBuscada.obtenerDiasSemanales();
                        subMenuVerDias(scanner, colDias);
                    }
                    break;
            }
        }
    }

    private static void imprimirMes(Mes mes){
        Locale espaniol = Locale.forLanguageTag("es-MX");
        String nombreMes = mes.getFechaInicialMes().getMonth().getDisplayName(TextStyle.FULL, espaniol);
        System.out.println("- ".repeat(30));
        System.out.println(); 
        System.out.println(nombreMes.substring(0,1).toUpperCase()+nombreMes.substring(1)+" "+mes.getFechaInicialMes().getYear());
        System.out.println("Calorias totales: "+mes.calcularCaloriasTotales()+"  Proteinas Totales: "+mes.contarMacros(CriterioSuma.PROTEINAS)+
        "\nGrasas Totales: "+mes.contarMacros(CriterioSuma.GRASAS)+"  Carbohidratos Totales: "+mes.contarMacros(CriterioSuma.CARBOHIDRATOS));
        System.out.println();
        System.out.println("- ".repeat(30)); 

    }

    public static void subMenuVerMeses(Scanner scanner, ColeccionMeses colMeses){
        if(colMeses.getColMeses().size() == 0){
            System.out.println("No se encuentran meses registrados");
            return;
        }else{
            for(Mes mes: colMeses.getColMeses().values()){
                imprimirMes(mes);
            }
        }

        String opcion;
        boolean enBucle = true;
        while(enBucle){
            System.out.println("- ".repeat(30));
            System.out.println();   
            System.out.println("Escribe el Mes y Año ejemplo 2026-12 (AAAA-MM)");  
            System.out.println("M. volver a mostrar todos los meses"); 
            System.out.println("S. Salir");           
            System.out.println();
            System.out.println("- ".repeat(30));
            opcion = scanner.nextLine().trim();
            YearMonth anioMes;

            switch (opcion) {
                case "S","s":
                    enBucle = false;
                    break;
            
                case "M", "m":
                    for(Mes mes: colMeses.getColMeses().values()){
                        imprimirMes(mes);
                    }
                    break;

                default:
                    try{
                        anioMes = YearMonth.parse(opcion);
                    }catch(DateTimeParseException e){
                        System.out.println("Error el formato debe ser: AAAA-MM ejemplo 2026-08");
                        continue;
                    }
                    try{
                        Mes mesBuscado = colMeses.buscarMes(anioMes);
                        List<Semana> colSemanas = mesBuscado.getSemanas();
                        subMenuVerSemanas(scanner, colSemanas);
                    }catch(MesInexistenteException e){
                        System.out.println(e.getMessage());
                    }
                    break;
            }
        }
    }

    public static void subMenuBuscar(Scanner scanner, ColeccionMeses colMeses){
        String opcion;
        boolean enBucle = true;
        while(enBucle){
            System.out.println("- ".repeat(30));
            System.out.println();                    
            System.out.println("Por que tipo quieres buscar tus comidas");
            System.out.println("N. Nombre");
            System.out.println("K. Calorias");
            System.out.println("P. Proteinas");
            System.out.println("G. Grasas");
            System.out.println("C. Carbohidratos");   
            System.out.println("S. Salir");                   
            System.out.println();
            System.out.println("- ".repeat(30));
            opcion = scanner.nextLine();
            List<Comida> colComida = colMeses.obtenerColComidas();
            switch (opcion.toUpperCase()) {
                case "N":
                    imprimirListaComidaBuscadaNombre(scanner, colComida);
                    break;
                
                case "K":
                    imprimirListaBuscadaMacrosCalorias(colComida, scanner, "calorias", CriterioBusqueda.CALORIAS);
                    break;

                case "P":
                    imprimirListaBuscadaMacrosCalorias(colComida, scanner, "proteinas", CriterioBusqueda.PROTEINAS);
                    break;

                case "G":
                    imprimirListaBuscadaMacrosCalorias(colComida, scanner, "grasas", CriterioBusqueda.GRASAS);
                    break;

                case "C":
                    imprimirListaBuscadaMacrosCalorias(colComida, scanner, "carbohidratos", CriterioBusqueda.CARBOHIDRATOS);
                    break;

                case "S":
                    enBucle = false;
                    break;

                default:
                    System.out.println("Opcion Invalida");
                    break;
            }
        }
    }
    
    public static void imprimirListaComidaBuscadaNombre(Scanner scanner, List<Comida> colComidas){
        boolean enBucle = true;
        String nombre;
        List<Comida> resultadoComidas= new ArrayList<>();
        while(enBucle){
            System.out.println("- ".repeat(30));
            System.out.println();                    
            System.out.println("Escribe la comida que estas buscando");      
            System.out.println("Enter. Salir");  
            System.out.println();
            System.out.println("- ".repeat(30));
            nombre = scanner.nextLine().trim();
            switch (nombre) {
                case "":
                    enBucle = false;
                    break;
            
                default:
                    try{
                        resultadoComidas = Buscador.buscarPorNombre(colComidas, nombre);
                    }catch(IllegalArgumentException e){
                        System.out.println(e.getMessage());
                        continue;
                    }
                    if(resultadoComidas.size() == 0){
                        System.out.println("Comida no encontrada");
                    }else{
                        for(Comida comida: resultadoComidas){
                            imprimirComida(comida);
                        }
                    }
                    break;
            }
        }
    }

    private static void imprimirSoloListaComida(List<Comida> colComidas){
        for(Comida comida: colComidas){
            imprimirComida(comida);
        }
    }

    public static void imprimirListaBuscadaMacrosCalorias(List<Comida> colComidas, Scanner scanner, String tipo, CriterioBusqueda crit){

        float valor = obtenerMacrosValidos(scanner, tipo);
        try{
            List<Comida> colComidaResult = Buscador.buscarPorValor(colComidas, valor, crit);
            if(colComidaResult.size()==0){
                System.out.println("No se encontraron comidas con esa cantidad");
            }else{
                imprimirSoloListaComida(colComidaResult);
            }
        }catch(IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
        
                 
    }
}
