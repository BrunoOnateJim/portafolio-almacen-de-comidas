package io.github.brunoonatejim;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.nio.file.Path;

import io.github.brunoonatejim.modelo.Comida;
import io.github.brunoonatejim.modelo.Dia;
import io.github.brunoonatejim.modelo.ErrorDeArchivoException;
import io.github.brunoonatejim.modelo.LectorEscritorCSV;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        Comida comida1 = new Comida("Tacos al, \"pastor\"", 500, 30.4f, 50.6f, 40.9f); 
        Comida comida2 = new Comida("Piña cón limón", 250, 15.7f, 10.6f, 4.6f);
        Dia dia1 = new Dia(LocalDate.now());
        dia1.agregarComida(comida1);
        dia1.agregarComida(comida2);
        List<Dia> colDias = new ArrayList<>();
        colDias.add(dia1);
        try{
            LectorEscritorCSV.guardarDiasEnCSV(colDias,Path.of("/home/bruno-ojr/Descargas/prueba.csv"));
        }catch(ErrorDeArchivoException e){
            System.out.println(e.getMessage());
        }

        List<Dia> diasCol;
        try{
            diasCol = LectorEscritorCSV.leerDiasDeCSV(Path.of("/home/bruno-ojr/Descargas/prueba.csv"));
            for(Dia dia:diasCol){
                for(Comida comida: dia.getComidas()){
                    System.out.println(comida.getNombre());
                }
            }
        }catch(ErrorDeArchivoException e){
            System.out.println(e.getMessage());
        }
        
        System.out.println( "Hello World!" );


    }
}
