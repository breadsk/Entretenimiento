/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import dao.ContenidoDAO;
import dao.ContenidoDAOImpl;
import model.*;
import java.util.List;
import model.VideoJuego;

/**
 *
 * @author nikom
 */
public class ContenidoController {
     private ContenidoDAO contenidoDAO;
    
    public ContenidoController() {
        this.contenidoDAO = new ContenidoDAOImpl();
    }
    
    // ==================== MÉTODOS PARA AGREGAR ====================
    
    public boolean agregarPelicula(String titulo, int anio, String genero, 
                                  String director, int duracion) throws Exception {
        Pelicula pelicula = new Pelicula(titulo, anio, genero, director, duracion);
        return contenidoDAO.guardarContenido(pelicula);
    }
    
    public boolean agregarSerie(String titulo, int anio, String genero, 
                               int temporadas, int episodios) throws Exception {
        Serie serie = new Serie(titulo, anio, genero, temporadas, episodios);
        return contenidoDAO.guardarContenido(serie);
    }
    
    public boolean agregarLibro(String titulo, int anio, String genero, 
                               String autor, int paginas) throws Exception {
        Libro libro = new Libro(titulo, anio, genero, autor, paginas);
        return contenidoDAO.guardarContenido(libro);
    }
    
    public boolean agregarVideoJuego(String titulo, int anio, String genero, 
                                    String plataforma, String desarrollador) throws Exception {
        VideoJuego videoJuego = new VideoJuego(titulo, anio, genero, plataforma, desarrollador);
        return contenidoDAO.guardarContenido(videoJuego);
    }
    
    // ==================== MÉTODOS PARA BUSCAR/FILTRAR ====================
    
    public List<Contenido> obtenerTodosLosContenidos() {
        return contenidoDAO.obtenerTodos();
    }
    
    public List<Contenido> buscarPorTitulo(String titulo) throws Exception {
        return contenidoDAO.buscarPorTitulo(titulo);
    }
    
    public List<Contenido> filtrarPorTipo(String tipo) throws Exception {
        return contenidoDAO.buscarPorTipo(tipo);
    }
    
    public List<Contenido> filtrarPorGenero(String genero) throws Exception {
        return contenidoDAO.buscarPorGenero(genero);
    }
    
    public Contenido buscarPorId(int id) throws Exception {
        return contenidoDAO.buscarPorId(id);
    }
    
    // ==================== MÉTODOS PARA ACTUALIZAR ====================
    
    public boolean actualizarPelicula(int id, String titulo, int anio, String genero, 
                                     String director, int duracion) throws Exception {
        Pelicula pelicula = new Pelicula(titulo, anio, genero, director, duracion);
        pelicula.setId(id);
        return contenidoDAO.actualizarContenido(pelicula);
    }
    
    public boolean actualizarSerie(int id, String titulo, int anio, String genero, 
                                  int temporadas, int episodios) throws Exception {
        Serie serie = new Serie(titulo, anio, genero, temporadas, episodios);
        serie.setId(id);
        return contenidoDAO.actualizarContenido(serie);
    }
    
    public boolean actualizarLibro(int id, String titulo, int anio, String genero, 
                                  String autor, int paginas) throws Exception {
        Libro libro = new Libro(titulo, anio, genero, autor, paginas);
        libro.setId(id);
        return contenidoDAO.actualizarContenido(libro);
    }
    
    public boolean actualizarVideoJuego(int id, String titulo, int anio, String genero, 
                                       String plataforma, String desarrollador) throws Exception {
        VideoJuego videoJuego = new VideoJuego(titulo, anio, genero, plataforma, desarrollador);
        videoJuego.setId(id);
        return contenidoDAO.actualizarContenido(videoJuego);
    }
    
    // Método genérico para actualizar cualquier contenido (POLIMORFISMO)
    public boolean actualizarContenido(Contenido contenido) throws Exception {
        return contenidoDAO.actualizarContenido(contenido);
    }
    
    // ==================== MÉTODOS PARA ELIMINAR ====================
    
    public boolean eliminarContenido(int id) throws Exception {
        return contenidoDAO.eliminarContenido(id);
    }
    
    public boolean eliminarContenidoPorTitulo(String titulo) throws Exception {
        List<Contenido> contenidos = contenidoDAO.buscarPorTitulo(titulo);
        if (!contenidos.isEmpty()) {
            return contenidoDAO.eliminarContenido(contenidos.get(0).getId());
        }
        return false;
    }
    
    // ==================== MÉTODOS PARA ESTADÍSTICAS ====================
    
    public int obtenerTotalContenidos() {
        return contenidoDAO.obtenerTodos().size();
    }
    
    public int obtenerCantidadPorTipo(String tipo) throws Exception {
        return contenidoDAO.buscarPorTipo(tipo).size();
    }
    
    public int obtenerCantidadPeliculas() throws Exception {
        return contenidoDAO.buscarPorTipo("PELICULA").size();
    }
    
    public int obtenerCantidadSeries() throws Exception {
        return contenidoDAO.buscarPorTipo("SERIE").size();
    }
    
    public int obtenerCantidadLibros() throws Exception {
        return contenidoDAO.buscarPorTipo("LIBRO").size();
    }
    
    public int obtenerCantidadVideoJuegos() throws Exception {
        return contenidoDAO.buscarPorTipo("VIDEOJUEGO").size();
    }
    
    public String obtenerEstadisticasTexto() {
        List<Contenido> todos = contenidoDAO.obtenerTodos();
        int peliculas = 0, series = 0, libros = 0, videojuegos = 0;
        
        for (Contenido contenido : todos) {
            switch (contenido.getTipo()) {
                case "PELICULA": peliculas++; break;
                case "SERIE": series++; break;
                case "LIBRO": libros++; break;
                case "VIDEOJUEGO": videojuegos++; break;
            }
        }
        
        return String.format(
            "=== ESTADÍSTICAS ===\n" +
            "Películas: %d\n" +
            "Series: %d\n" +
            "Libros: %d\n" +
            "Videojuegos: %d\n" +
            "Total: %d elementos",
            peliculas, series, libros, videojuegos, todos.size()
        );
    }
    
    public void mostrarEstadisticas() {
        System.out.println(obtenerEstadisticasTexto());
    }
    
    // ==================== MÉTODOS PARA VERIFICAR EXISTENCIA ====================
    
    public boolean existeContenidoConTitulo(String titulo) throws Exception {
        return !contenidoDAO.buscarPorTitulo(titulo).isEmpty();
    }
    
    public boolean existeContenidoConId(int id) throws Exception {
        return contenidoDAO.buscarPorId(id) != null;
    }
    
    // ==================== MÉTODOS PARA MOSTRAR INFORMACIÓN ====================
    
    public void mostrarTodosLosContenidos() {
        List<Contenido> contenidos = contenidoDAO.obtenerTodos();
        
        if (contenidos.isEmpty()) {
            System.out.println("No hay contenidos en la biblioteca.");
            return;
        }
        
        System.out.println("=== TODOS LOS CONTENIDOS (" + contenidos.size() + ") ===");
        for (Contenido contenido : contenidos) {
            contenido.mostrarDetalles();
            System.out.println("------------------------");
        }
    }
    
    public void mostrarContenidosPorTipo(String tipo) throws Exception {
        List<Contenido> contenidos = contenidoDAO.buscarPorTipo(tipo);
        
        if (contenidos.isEmpty()) {
            System.out.println("No hay contenidos del tipo: " + tipo);
            return;
        }
        
        System.out.println("=== " + tipo.toUpperCase() + "S (" + contenidos.size() + ") ===");
        for (Contenido contenido : contenidos) {
            contenido.mostrarDetalles();
            System.out.println("------------------------");
        }
    }
    
    public void mostrarPeliculas() throws Exception {
        mostrarContenidosPorTipo("PELICULA");
    }
    
    public void mostrarSeries() throws Exception {
        mostrarContenidosPorTipo("SERIE");
    }
    
    public void mostrarLibros() throws Exception {
        mostrarContenidosPorTipo("LIBRO");
    }
    
    public void mostrarVideoJuegos() throws Exception {
        mostrarContenidosPorTipo("VIDEOJUEGO");
    }
    
    public void mostrarBusqueda(String criterio) throws Exception {
        List<Contenido> resultados = contenidoDAO.buscarPorTitulo(criterio);
        
        if (resultados.isEmpty()) {
            System.out.println("No se encontraron contenidos con: '" + criterio + "'");
            return;
        }
        
        System.out.println("=== RESULTADOS DE BÚSQUEDA (" + resultados.size() + ") ===");
        for (Contenido contenido : resultados) {
            contenido.mostrarDetalles();
            System.out.println("------------------------");
        }
    }
    
    // ==================== MÉTODOS PARA OBTENER INFORMACIÓN ESPECÍFICA ====================
    
    public String obtenerInfoContenido(int id) throws Exception {
        Contenido contenido = contenidoDAO.buscarPorId(id);
        if (contenido != null) {
            return contenido.getInfoBasica();
        }
        return "Contenido no encontrado con ID: " + id;
    }
    
    public List<String> obtenerTodosLosGeneros() {
        List<Contenido> contenidos = contenidoDAO.obtenerTodos();
        return contenidos.stream()
                .map(Contenido::getGenero)
                .distinct()
                .toList();
    }
    
    public List<String> obtenerTodosLosTitulos() {
        List<Contenido> contenidos = contenidoDAO.obtenerTodos();
        return contenidos.stream()
                .map(Contenido::getTitulo)
                .toList();
    }
    
    // ==================== MÉTODOS PARA VALIDACIÓN ====================
    
    public boolean validarAnio(int anio) {
        return anio >= 1800 && anio <= java.time.Year.now().getValue();
    }
    
    public boolean validarDuracion(int duracion) {
        return duracion > 0 && duracion <= 1000; // máximo 1000 minutos
    }
    
    public boolean validarPaginas(int paginas) {
        return paginas > 0 && paginas <= 5000; // máximo 5000 páginas
    }
    
    public boolean validarTemporadas(int temporadas) {
        return temporadas > 0 && temporadas <= 50; // máximo 50 temporadas
    }
    
    public boolean validarEpisodios(int episodios) {
        return episodios > 0 && episodios <= 1000; // máximo 1000 episodios
    }
    
    // ==================== MÉTODOS PARA OBTENER DATOS PARA COMBOBOXES ====================
    
    public String[] obtenerTiposContenido() {
        return new String[]{"PELICULA", "SERIE", "LIBRO", "VIDEOJUEGO"};
    }
    
    public String[] obtenerGenerosDisponibles() {
        List<String> generos = obtenerTodosLosGeneros();
        return generos.toArray(new String[0]);
    }
    
    // ==================== MÉTODOS PARA BÚSQUEDA AVANZADA ====================
    
    public List<Contenido> buscarPorAnio(int anio) {
        List<Contenido> todos = contenidoDAO.obtenerTodos();
        return todos.stream()
                .filter(contenido -> contenido.getAnio() == anio)
                .toList();
    }
    
    public List<Contenido> buscarPorRangoDeAnios(int anioInicio, int anioFin) {
        List<Contenido> todos = contenidoDAO.obtenerTodos();
        return todos.stream()
                .filter(contenido -> contenido.getAnio() >= anioInicio && contenido.getAnio() <= anioFin)
                .toList();
    }
    
    // ==================== MÉTODOS PARA GESTIÓN DE LA BIBLIOTECA ====================
    
    public void limpiarBiblioteca() throws Exception {
        List<Contenido> contenidos = contenidoDAO.obtenerTodos();
        for (Contenido contenido : contenidos) {
            contenidoDAO.eliminarContenido(contenido.getId());
        }
    }
    
    public boolean estaVacia() {
        return contenidoDAO.obtenerTodos().isEmpty();
    }
    
    // ==================== MÉTODOS PARA EXPORTAR DATOS ====================
    
    public String exportarBibliotecaTexto() {
        List<Contenido> contenidos = contenidoDAO.obtenerTodos();
        StringBuilder sb = new StringBuilder();
        
        sb.append("BIBLIOTECA MULTIMEDIA - EXPORTACIÓN\n");
        sb.append("====================================\n\n");
        
        for (Contenido contenido : contenidos) {
            sb.append("TIPO: ").append(contenido.getTipo()).append("\n");
            sb.append("TÍTULO: ").append(contenido.getTitulo()).append("\n");
            sb.append("AÑO: ").append(contenido.getAnio()).append("\n");
            sb.append("GÉNERO: ").append(contenido.getGenero()).append("\n");
            
            if (contenido instanceof Pelicula pelicula) {
                sb.append("DIRECTOR: ").append(pelicula.getDirector()).append("\n");
                sb.append("DURACIÓN: ").append(pelicula.getDuracion()).append(" min\n");
            } else if (contenido instanceof Serie serie) {
                sb.append("TEMPORADAS: ").append(serie.getTemporadas()).append("\n");
                sb.append("EPISODIOS: ").append(serie.getEpisodios()).append("\n");
            } else if (contenido instanceof Libro libro) {
                sb.append("AUTOR: ").append(libro.getAutor()).append("\n");
                sb.append("PÁGINAS: ").append(libro.getPaginas()).append("\n");
            } else if (contenido instanceof VideoJuego videoJuego) {
                sb.append("PLATAFORMA: ").append(videoJuego.getPlataforma()).append("\n");
                sb.append("DESARROLLADOR: ").append(videoJuego.getDesarrollador()).append("\n");
            }
            
            sb.append("----------------------------------------\n");
        }
        
        sb.append("\nTotal: ").append(contenidos.size()).append(" elementos\n");
        
        return sb.toString();
    }
}
