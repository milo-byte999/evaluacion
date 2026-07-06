package models;

public class Estudiante1 implements Comparable<Estudiante1>{

    private String nombre;
    private double nota;

    public Estudiante1(String nombre, double nota) {
        this.nombre = nombre;
        this.nota = nota;
    }

    public String getNombre() {
        return nombre;
    }

    public double getNota() {
        return nota;
    }

    @Override
    public int compareTo(Estudiante1 o) {

        int comparacionNota = Double.compare(o.nota, this.nota);
        if(comparacionNota != 0){
            return comparacionNota;
        }

        return this.nombre.compareToIgnoreCase(o.nombre);
    }

    @Override
    public String toString() {
        return nombre + " (" + nota + ")";
    }

    

    
    

    
}
