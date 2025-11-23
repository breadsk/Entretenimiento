/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author nikom
 */
public abstract class Contenido {
    protected int id;
    protected String titulo;
    protected int anio;
    protected String genero;
    
    // Constructores, getters, setters básicos
    public Contenido() {}
    
    public Contenido(String titulo, int anio, String genero) {
        this.titulo = titulo;
        this.anio = anio;
        this.genero = genero;
    }
    
    // Getters y setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public int getAnio() { return anio; }
    public void setAnio(int anio) { this.anio = anio; }
    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }
    
    // MÉTODOS ABSTRACTOS PARA POLIMORFISMO
    public abstract String getTipo();
    public abstract void mostrarDetalles();
    
    // Método polimórfico común
    public String getInfoBasica() {
        return getTipo() + ": " + titulo + " (" + anio + ")";
    }
}
