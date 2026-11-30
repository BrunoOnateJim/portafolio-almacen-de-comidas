package io.github.brunoonatejim.modelo;

public class ErrorDeArchivoException extends Exception {
    
    public ErrorDeArchivoException(String mensaje){
        super(mensaje);
    }

    public ErrorDeArchivoException(String mensaje, Throwable causa){
        super(mensaje, causa);
    }
}
