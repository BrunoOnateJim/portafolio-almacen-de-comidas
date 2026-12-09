package io.github.brunoonatejim.modelo;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.Collections;
import java.util.Map;
import java.util.TreeMap;
import java.util.ArrayList;
import java.util.List;
import java.time.DayOfWeek;
import java.time.temporal.TemporalAdjusters;

public class ColeccionMeses {
    private final Map<YearMonth, Mes> colMeses;

    public ColeccionMeses(){
        this.colMeses = new TreeMap<>();
    }

    public Map<YearMonth, Mes> getColMeses(){
        return Collections.unmodifiableMap(colMeses);
    }

    public void agregarMes(Mes mes){
        if(mes == null){
            throw new IllegalArgumentException("No se pueden poner meses vacios");
        }
        YearMonth yearMes = YearMonth.from(mes.getFechaInicialMes());
        if(colMeses.containsKey(yearMes)){
            throw new IllegalArgumentException("Este mes ya existe");
        }
        colMeses.put(yearMes, mes);
    }

    public Mes buscarMes(YearMonth clave) throws MesInexistenteException{
        if(clave == null){
            throw new IllegalArgumentException("No se puede enviar clave vacia");
        }
        if(!colMeses.containsKey(clave)){
            throw new MesInexistenteException("Este mes no existe");
        }
        Mes mes = colMeses.get(clave);
        return mes;
    }
    //el metodo es publico porque se usara para obtener las semanas unicas en menu, regresa un TreeMap nuevo de las semanas unicas
    public Map<LocalDate, Semana> obtenerSemanasUnicas(){
        Map<LocalDate, Semana> semUnicas = new TreeMap<>();
        for(Mes mes: colMeses.values()){
            for(Semana semana: mes.getSemanas()){
                LocalDate fecha = semana.getFechaInicial();
                semUnicas.put(fecha, semana);
            }
        }
        return semUnicas;
    }

    public List<Comida> obtenerColComidas(){
        Map<LocalDate, Semana> semUnicas = obtenerSemanasUnicas();
        List<Comida> colComidas = new ArrayList<>();
        for(Semana semana: semUnicas.values()){
            colComidas.addAll(semana.obtenerComidasSemanales());
        }
        return colComidas;
    }

    public List<Dia> obtenerColDias(){
        Map<LocalDate, Semana> semUnicas = obtenerSemanasUnicas();
        List<Dia> colDias = new ArrayList<>();
        for(Semana semana: semUnicas.values()){
            colDias.addAll(semana.obtenerDiasSemanales());
        }
        return colDias;
    }

    public void agregarDia(Dia dia){
        if(dia == null){
            throw new IllegalArgumentException("No se pueden agregar dias vacios");
        }
        LocalDate fechaInSem = dia.getFecha().with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY));
        Map<LocalDate, Semana> semUnicas = obtenerSemanasUnicas();
        Semana semana;
        if(!semUnicas.containsKey(fechaInSem)){
            semana = new Semana(fechaInSem);
        }else{
            semana = semUnicas.get(fechaInSem);
        }
        semana.agregarDia(dia);
        YearMonth yMDeLun = YearMonth.from(fechaInSem);
        YearMonth yMDeDom = YearMonth.from(fechaInSem.plusDays(6));
        Mes mes;
        

        if(!yMDeDom.equals(yMDeLun)){
            Mes mesDos;
            if(!colMeses.containsKey(yMDeDom)){
                mesDos = new Mes(fechaInSem.plusDays(6).withDayOfMonth(1));
                colMeses.put(yMDeDom, mesDos);
            }else{
                mesDos = colMeses.get(yMDeDom);
            }
            if(!mesDos.buscarSiSemanaExiste(fechaInSem)){
                mesDos.agregarSemana(semana);
            }  
        }

        if(!colMeses.containsKey(yMDeLun)){
            mes = new Mes(fechaInSem.withDayOfMonth(1));
            colMeses.put(yMDeLun, mes);
        }else{
            mes = colMeses.get(yMDeLun);
        }
        
        if(!mes.buscarSiSemanaExiste(fechaInSem)){
            mes.agregarSemana(semana);
        }
    }

    public void agregarDias(List<Dia> colDias){
        if(colDias == null){
            throw new IllegalArgumentException("No se aceptan listas nulas");
        }
        for(Dia dia: colDias){
            agregarDia(dia);
        }
    }
 //verificar que quien llame al metodo verifique si regro null
    public Dia buscarDia(LocalDate fecha){
        if(fecha == null){
            throw new IllegalArgumentException("No se acepta fecha nula");
        }
        for(Dia dia: obtenerColDias()){
            if(dia.getFecha().isEqual(fecha)){
                return dia;
            }
        }
        return null;
    }
}
