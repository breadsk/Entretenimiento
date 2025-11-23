/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author nikom
 */
public class Pelicula extends Contenido {
    private String director;
    private int duracion;
    
    public Pelicula() {}
    
    public Pelicula(String titulo, int anio, String genero, String director, int duracion) {
        super(titulo, anio, genero);
        this.director = director;
        this.duracion = duracion;
    }
    
    @Override
    public String getTipo() {
        return "PELICULA";
    }
    
    @Override
    public void mostrarDetalles() {
        System.out.println("🎬 " + getInfoBasica());
        System.out.println("   Director: " + director);
        System.out.println("   Duración: " + duracion + " min");
        System.out.println("   Género: " + getGenero());
    }
    
    // Getters y setters específicos
    public String getDirector() { return director; }
    public void setDirector(String director) { this.director = director; }
    public int getDuracion() { return duracion; }
    public void setDuracion(int duracion) { this.duracion = duracion; }
}
