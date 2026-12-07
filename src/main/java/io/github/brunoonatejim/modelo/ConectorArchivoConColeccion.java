package io.github.brunoonatejim.modelo;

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
}
