package io.github.brunoonatejim;

import io.github.brunoonatejim.modelo.Menu;
import io.github.brunoonatejim.modelo.CreadorRutaCSV;
import java.nio.file.Path;
import io.github.brunoonatejim.modelo.ColeccionMeses;
import io.github.brunoonatejim.modelo.ConectorArchivoConColeccion;
import io.github.brunoonatejim.modelo.ErrorDeArchivoException;


public class App 
{
    public static void main( String[] args ){
        Path ruta = CreadorRutaCSV.obtenerRutaLecturaEscrituraCSV();
        ColeccionMeses colMeses;
        try{
            colMeses = ConectorArchivoConColeccion.obtenerColMesesDesdeCSV(ruta);
        }catch(ErrorDeArchivoException e){
            System.out.println("Error al leer el archivo CSV se encuentra dañado en: "+ruta+"\n"+ e.getMessage());
            return;
        }
        Menu.mostrarMenu(colMeses, ruta);
    }
}
