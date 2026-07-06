package controllers;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import models.Estudiante1;

public class Estudiante1Controller {

    public Set<Estudiante1> ordenarPorNota (List<Estudiante1> estudiantes1){

        Set<Estudiante1> estudiantesOrdenados = new TreeSet<>();

        for(Estudiante1 e : estudiantes1){
            estudiantesOrdenados.add(e);
        }

        for(Estudiante1 e : estudiantesOrdenados){
            System.out.println(e);
        }
        return estudiantesOrdenados;
        
    }

    public Map<String, Integer> agruparAprobados(List<Estudiante1> estudiantes1) {
        Map<String, Integer> conteo = new HashMap<>();
        
        conteo.put("Aprobados", 0);
        conteo.put("Reprobados", 0);

        for (Estudiante1 e : estudiantes1) {

            if (e.getNota() >= 7.0) {
                conteo.put("Aprobados", conteo.get("Aprobados") + 1);
            } else {
                conteo.put("Reprobados", conteo.get("Reprobados") + 1);
            }

        }
        for (Map.Entry<String, Integer> entry : conteo.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
        return conteo;
    }
    
}
