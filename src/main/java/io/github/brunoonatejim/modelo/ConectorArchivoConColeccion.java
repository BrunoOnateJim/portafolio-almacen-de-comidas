package io.github.brunoonatejim.modelo;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;


public class ConectorArchivoConColeccion {
    
    public static ColeccionMeses obtenerColMesesDesdeCSV(Path ruta)throws ErrorDeArchivoException{
        if(ruta == null){
            throw new IllegalArgumentException("No se permite ruta null");
        }
        ColeccionMeses colMeses = new ColeccionMeses();
        
        if(Files.exists(ruta)){
            List <Dia> colDias = LectorEscritorCSV.leerDiasDeCSV(ruta);
            colMeses.agregarDias(colDias);
        }
        return colMeses;
    }

    public static void guardarColMesesEnCSV(Path ruta, ColeccionMeses colMeses)throws ErrorDeArchivoException{
        if(ruta == null){
            throw new IllegalArgumentException("No se permite ruta nula");
        }
        if(colMeses == null){
            throw new IllegalArgumentException("No se permite Coleccion de Meses nula");
        }
        try{
            if(ruta.getParent() != null){
                Files.createDirectories(ruta.getParent());
            }
        }catch(IOException e){
            throw new ErrorDeArchivoException("Error al crear las carpetas", e);
        }
        List<Dia> colDias = colMeses.obtenerColDias();
        LectorEscritorCSV.guardarDiasEnCSV(colDias, ruta);

    }
}
