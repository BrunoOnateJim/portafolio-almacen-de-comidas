package io.github.brunoonatejim.modelo;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.time.DateTimeException;
import java.time.LocalDate;

public class LectorEscritorCSV {

    public static void guardarDiasEnCSV(List<Dia> colDias, Path ruta) throws ErrorDeArchivoException{
        if(colDias == null){
            throw new IllegalArgumentException("No se permiten listas nulas");
        }
        if(ruta == null){
            throw new IllegalArgumentException("No se permite ruta nula");
        }
        for(Dia dia: colDias){
            if(dia == null){
                throw new IllegalArgumentException("No se permiten dias nulos");
            }
        }

        try(BufferedWriter writer = Files.newBufferedWriter(ruta, StandardCharsets.UTF_8)){
            writer.write(PreparadorCSV.crearEncabezadoCSV());
            writer.newLine();
            
            for(Dia dia:colDias){
                for(Comida comida: dia.getComidas()){
                    String linea = PreparadorCSV.crearLineaCSV(comida, dia);
                    writer.write(linea);
                    writer.newLine();
                }
            }
        }catch(IOException e){
            throw new ErrorDeArchivoException("Fallo al escribir el CSV", e);
        }
    }

    public static List<Dia> leerDiasDeCSV(Path ruta) throws ErrorDeArchivoException{
        if(ruta == null){
            throw new IllegalArgumentException("No se permite ruta nula");
        }
        if(!Files.exists(ruta)){
            throw new ErrorDeArchivoException("No existe el archivo");
        }
        List<Dia> colDias = new ArrayList<>();
        Map<LocalDate, List<Comida>> porFecha = new LinkedHashMap<>();

        try(BufferedReader reader = Files.newBufferedReader(ruta, StandardCharsets.UTF_8)){
            reader.readLine();
            String linea;
            while((linea = reader.readLine()) != null){
                if(linea.isBlank()){
                    continue;
                }
                List<String> columnas = PreparadorCSV.separarColumnas(linea);
                if(columnas.size() < 6){
                    throw new ErrorDeArchivoException("No se permite linea incompleta");
                }
                LocalDate fecha;
                String nombre;
                int calorias;
                float proteinas;
                float grasas;
                float carbohidratos;
                try{
                    fecha = LocalDate.parse(columnas.get(0).trim());
                    nombre = columnas.get(1);
                    calorias = Integer.parseInt(columnas.get(2).trim());
                    proteinas = Float.parseFloat(columnas.get(3).trim());
                    grasas = Float.parseFloat(columnas.get(4).trim());
                    carbohidratos = Float.parseFloat(columnas.get(5).trim());
                }catch(NumberFormatException | DateTimeException e){
                    throw new ErrorDeArchivoException("error al convertir los datos", e);
                }

                Comida comida;
                try{
                    comida = new Comida(nombre, calorias, proteinas, grasas, carbohidratos);
                }catch(IllegalArgumentException e){
                    throw new ErrorDeArchivoException("Error al crear la comida", e);
                }
                List<Comida> listaDia = porFecha.get(fecha);
                if(listaDia == null){
                    listaDia = new ArrayList<>();
                    porFecha.put(fecha, listaDia);
                }
                listaDia.add(comida);
            }
        }catch(IOException e){
            throw new ErrorDeArchivoException("Fallo al leer CSV", e);
        }

        for(Map.Entry<LocalDate, List<Comida>> entrada: porFecha.entrySet()){
            Dia dia = new Dia(entrada.getKey());
            for(Comida comida:entrada.getValue()){
                dia.agregarComida(comida);
            }
            colDias.add(dia);
        }
        return colDias;

    }
    
}
