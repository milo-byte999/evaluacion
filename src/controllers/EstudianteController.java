package controllers;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

import models.Estudiante;

public class EstudianteController {
 
    public Set<Estudiante> filtrarYOrdenar(List<Estudiante> estudiantes,
                                             double notaMinima) {

    Set<Estudiante> estudiantesFiltrados = new TreeSet<>((e1, e2) -> {

        int comparacionNota = Double.compare(e1.getNota(), e2.getNota());
        if(comparacionNota != 0){
            return comparacionNota;
        }

        return e1.getNombre().compareToIgnoreCase(e2.getNombre());
    });

    for(Estudiante e : estudiantes){
        if(e.getNota() >= notaMinima){
            estudiantesFiltrados.add(e);
        }
    }

    for(Estudiante e : estudiantesFiltrados){
        System.out.println(e);
    }

    return estudiantesFiltrados;
    }

    public Map<String, Set<String>> agruparPorNotas(List<Estudiante> estudiantes) {
         Map<String, Set<String>> grupos = new TreeMap<>();

         grupos.put("Excelente", new LinkedHashSet<>());
         grupos.put("Bueno", new LinkedHashSet<>());
         grupos.put("Regular", new LinkedHashSet<>());
         grupos.put("Insuficiente", new LinkedHashSet<>());

         for(Estudiante e: estudiantes){
            String categoria;
                if(e.getNota() >= 9.0){
                    categoria = "Excelente";
                } else if(e.getNota() >= 7.0){
                    categoria = "Bueno";
                } else if(e.getNota() >= 5.0){
                    categoria = "Regular";
                } else {
                    categoria = "Insuficiente";
                } 

            Set<String> set = grupos.get(categoria);
            boolean existe = false;
                        for (String n : set) {
                if (n.equalsIgnoreCase(e.getNombre())) {
                    existe = true;
                    break;
                }
            }
            if (!existe) {
                set.add(e.getNombre());
            }
        }
        System.out.println(grupos);
        return grupos;
    }
}