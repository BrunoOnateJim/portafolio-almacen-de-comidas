package io.github.brunoonatejim.modelo;


import java.nio.file.Path;
import java.nio.file.Paths;


public class CreadorRutaCSV {
    
    public static Path obtenerRutaLecturaEscrituraCSV(){
        Path carpeta = Paths.get(System.getProperty("user.home"),"AppComidas","AlmacenComidasNoTocar");
        Path ruta = carpeta.resolve("AlmacenComidas.csv");
        return ruta;
    }
}
