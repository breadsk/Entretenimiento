/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author nikom
 */
public class Libro extends Contenido {
    private String autor;
    private int paginas;
    
    public Libro() {}
    
    public Libro(String titulo, int anio, String genero, String autor, int paginas) {
        super(titulo, anio, genero);
        this.autor = autor;
        this.paginas = paginas;
    }
    
    @Override
    public String getTipo() {
        return "LIBRO";
    }
    
    @Override
    public void mostrarDetalles() {
        System.out.println("📚 " + getInfoBasica());
        System.out.println("   Autor: " + autor);
        System.out.println("   Páginas: " + paginas);
        System.out.println("   Género: " + getGenero());
    }
    
    public String getAutor() { return autor; }
    public void setAutor(String autor) { this.autor = autor; }
    public int getPaginas() { return paginas; }
    public void setPaginas(int paginas) { this.paginas = paginas; }
}

