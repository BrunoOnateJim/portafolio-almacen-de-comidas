package io.github.brunoonatejim.modelo;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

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
    
}
