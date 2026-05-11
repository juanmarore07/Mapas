package datas;

import java.io.Serializable;

public class Repuesto implements Serializable {
    private String nombre;
    private int existencias;


    //Constructor
    public Repuesto(String nombre) {
        this.nombre = nombre;
        this.existencias = 1;
    }
    public Repuesto(String nombre, int existancias) {
        this.nombre = nombre;
        this.existencias = existancias;
    }

    //Getters y setters
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getExistencias() {
        return existencias;
    }
    public void setExistencias(int existencias) {
        this.existencias = existencias;
    }

    @Override
    public String toString() {
        return "Producto: " + this.nombre + " Existencias: " + this.existencias + "\n";
    }
}
