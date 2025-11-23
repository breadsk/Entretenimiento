/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author nikom
 */
public class VideoJuego extends Contenido {
    private String plataforma;
    private String desarrollador;
    
    public VideoJuego() {}
    
    public VideoJuego(String titulo, int anio, String genero, String plataforma, String desarrollador) {
        super(titulo, anio, genero);
        this.plataforma = plataforma;
        this.desarrollador = desarrollador;
    }
    
    @Override
    public String getTipo() {
        return "VIDEOJUEGO";
    }
    
    @Override
    public void mostrarDetalles() {
        System.out.println("🎮 " + getInfoBasica());
        System.out.println("   Plataforma: " + plataforma);
        System.out.println("   Desarrollador: " + desarrollador);
        System.out.println("   Género: " + getGenero());
    }
    
    public String getPlataforma() { return plataforma; }
    public void setPlataforma(String plataforma) { this.plataforma = plataforma; }
    public String getDesarrollador() { return desarrollador; }
    public void setDesarrollador(String desarrollador) { this.desarrollador = desarrollador; }
}