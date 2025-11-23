/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author nikom
 */
public class Serie extends Contenido {
    private int temporadas;
    private int episodios;
    
    public Serie() {}
    
    public Serie(String titulo, int anio, String genero, int temporadas, int episodios) {
        super(titulo, anio, genero);
        this.temporadas = temporadas;
        this.episodios = episodios;
    }
    
    @Override
    public String getTipo() {
        return "SERIE";
    }
    
    @Override
    public void mostrarDetalles() {
        System.out.println("📺 " + getInfoBasica());
        System.out.println("   Temporadas: " + temporadas);
        System.out.println("   Episodios: " + episodios);
        System.out.println("   Género: " + getGenero());
    }
    
    public int getTemporadas() { return temporadas; }
    public void setTemporadas(int temporadas) { this.temporadas = temporadas; }
    public int getEpisodios() { return episodios; }
    public void setEpisodios(int episodios) { this.episodios = episodios; }
}