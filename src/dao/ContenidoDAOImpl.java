/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import model.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author Nicolás Cáceres Latorre
 */
public class ContenidoDAOImpl implements ContenidoDAO{
    
    @Override
    public boolean guardarContenido(Contenido contenido){
        String sql = "INSERT INTO contenido(tipo,titulo,anio,genero,director,duracion,"+
                "temporadas,episodios,autor,paginas,plataformas,desarrollador) "+
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        //try-with-resources
        try (Connection conn = Conexion.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            // Campos comunes
            pstmt.setString(1, contenido.getTipo());
            pstmt.setString(2, contenido.getTitulo());
            pstmt.setInt(3, contenido.getAnio());
            pstmt.setString(4, contenido.getGenero());
            
            // Campos específicos según el tipo (POLIMORFISMO)
            if (contenido instanceof Pelicula pelicula) {
                pstmt.setString(5, pelicula.getDirector());
                pstmt.setInt(6, pelicula.getDuracion());
                pstmt.setNull(7, Types.INTEGER);
                pstmt.setNull(8, Types.INTEGER);
                pstmt.setNull(9, Types.VARCHAR);
                pstmt.setNull(10, Types.INTEGER);
                pstmt.setNull(11, Types.VARCHAR);
                pstmt.setNull(12, Types.VARCHAR);
                
            } else if (contenido instanceof Serie serie) {
                pstmt.setNull(5, Types.VARCHAR);
                pstmt.setNull(6, Types.INTEGER);
                pstmt.setInt(7, serie.getTemporadas());
                pstmt.setInt(8, serie.getEpisodios());
                pstmt.setNull(9, Types.VARCHAR);
                pstmt.setNull(10, Types.INTEGER);
                pstmt.setNull(11, Types.VARCHAR);
                pstmt.setNull(12, Types.VARCHAR);
                
            } else if (contenido instanceof Libro libro) {
                pstmt.setNull(5, Types.VARCHAR);
                pstmt.setNull(6, Types.INTEGER);
                pstmt.setNull(7, Types.INTEGER);
                pstmt.setNull(8, Types.INTEGER);
                pstmt.setString(9, libro.getAutor());
                pstmt.setInt(10, libro.getPaginas());
                pstmt.setNull(11, Types.VARCHAR);
                pstmt.setNull(12, Types.VARCHAR);
                
            } else if (contenido instanceof VideoJuego videoJuego) {
                pstmt.setNull(5, Types.VARCHAR);
                pstmt.setNull(6, Types.INTEGER);
                pstmt.setNull(7, Types.INTEGER);
                pstmt.setNull(8, Types.INTEGER);
                pstmt.setNull(9, Types.VARCHAR);
                pstmt.setNull(10, Types.INTEGER);
                pstmt.setString(11, videoJuego.getPlataforma());
                pstmt.setString(12, videoJuego.getDesarrollador());
            }
            
            int filasAfectadas = pstmt.executeUpdate();
            
            // Obtener el ID generado
            if (filasAfectadas > 0) {
                try (ResultSet generatedKeys = pstmt.getGeneratedKeys()) {
                    if (generatedKeys.next()) {
                        contenido.setId(generatedKeys.getInt(1));
                    }
                }
                return true;
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;    
    }
    
    @Override
    public List<Contenido> obtenerTodos(){
        List<Contenido> contenidos = new ArrayList<>();
        String sql = "SELECT * FROM contenidos ORDER BY titulo";
        
        //try-with-resources
        try(
                Connection conn = Conexion.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql);
                ResultSet rs = pstmt.executeQuery();
           ){
            while(rs.next()){
                Contenido contenido = mapearResultSetAContenido(rs);
                if(contenido != null){
                    contenidos.add(contenido);
                }
            }
            
        }catch(SQLException ex){
            ex.printStackTrace();
        }
        return contenidos;
    }
        
    @Override
    public boolean actualizarContenido(Contenido contenido) {
        String sql = "UPDATE contenidos SET titulo = ?, anio = ?, genero = ?, " +
                    "director = ?, duracion = ?, temporadas = ?, episodios = ?, " +
                    "autor = ?, paginas = ?, plataforma = ?, desarrollador = ? " +
                    "WHERE id = ? AND tipo = ?";
        
        try (Connection conn = Conexion.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            // Campos comunes
            pstmt.setString(1, contenido.getTitulo());
            pstmt.setInt(2, contenido.getAnio());
            pstmt.setString(3, contenido.getGenero());
            pstmt.setInt(12, contenido.getId());
            pstmt.setString(13, contenido.getTipo());
            
            // Campos específicos
            if (contenido instanceof Pelicula pelicula) {
                pstmt.setString(4, pelicula.getDirector());
                pstmt.setInt(5, pelicula.getDuracion());
                pstmt.setNull(6, Types.INTEGER);
                pstmt.setNull(7, Types.INTEGER);
                pstmt.setNull(8, Types.VARCHAR);
                pstmt.setNull(9, Types.INTEGER);
                pstmt.setNull(10, Types.VARCHAR);
                pstmt.setNull(11, Types.VARCHAR);
                
            } else if (contenido instanceof Serie serie) {
                pstmt.setNull(4, Types.VARCHAR);
                pstmt.setNull(5, Types.INTEGER);
                pstmt.setInt(6, serie.getTemporadas());
                pstmt.setInt(7, serie.getEpisodios());
                pstmt.setNull(8, Types.VARCHAR);
                pstmt.setNull(9, Types.INTEGER);
                pstmt.setNull(10, Types.VARCHAR);
                pstmt.setNull(11, Types.VARCHAR);
                
            } // ... similar para Libro y VideoJuego
            
            return pstmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
    
    @Override
    public boolean eliminarContenido(int id) {
        String sql = "DELETE FROM contenidos WHERE id = ?";
        
        try (Connection conn = Conexion.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            return pstmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
    
    @Override
    public Contenido buscarPorId(int id) {
        String sql = "SELECT * FROM contenidos WHERE id = ?";
        
        try (Connection conn = Conexion.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return mapearResultSetAContenido(rs);
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
    
    @Override
    public List<Contenido> buscarPorTitulo(String titulo) {
        List<Contenido> contenidos = new ArrayList<>();
        String sql = "SELECT * FROM contenidos WHERE titulo LIKE ? ORDER BY titulo";
        
        try (Connection conn = Conexion.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, "%" + titulo + "%");
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                Contenido contenido = mapearResultSetAContenido(rs);
                if (contenido != null) {
                    contenidos.add(contenido);
                }
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return contenidos;
    }
    
    @Override
    public List<Contenido> buscarPorTipo(String tipo) {
        List<Contenido> contenidos = new ArrayList<>();
        String sql = "SELECT * FROM contenidos WHERE tipo = ? ORDER BY titulo";
        
        try (Connection conn = Conexion.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, tipo.toUpperCase());
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                Contenido contenido = mapearResultSetAContenido(rs);
                if (contenido != null) {
                    contenidos.add(contenido);
                }
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return contenidos;
    }
    
    @Override
    public List<Contenido> buscarPorGenero(String genero) {
        List<Contenido> contenidos = new ArrayList<>();
        String sql = "SELECT * FROM contenidos WHERE genero LIKE ? ORDER BY titulo";
        
        try (Connection conn = Conexion.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, "%" + genero + "%");
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                Contenido contenido = mapearResultSetAContenido(rs);
                if (contenido != null) {
                    contenidos.add(contenido);
                }
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return contenidos;
    }
    
    private Contenido mapearResultSetAContenido(ResultSet rs) throws SQLException {
        String tipo = rs.getString("tipo");
        Contenido contenido = null;
        
        switch (tipo.toUpperCase()) {
            case "PELICULA":
                Pelicula pelicula = new Pelicula();
                pelicula.setId(rs.getInt("id"));
                pelicula.setTitulo(rs.getString("titulo"));
                pelicula.setAnio(rs.getInt("anio"));
                pelicula.setGenero(rs.getString("genero"));
                pelicula.setDirector(rs.getString("director"));
                pelicula.setDuracion(rs.getInt("duracion"));
                contenido = pelicula;
                break;
                
            case "SERIE":
                Serie serie = new Serie();
                serie.setId(rs.getInt("id"));
                serie.setTitulo(rs.getString("titulo"));
                serie.setAnio(rs.getInt("anio"));
                serie.setGenero(rs.getString("genero"));
                serie.setTemporadas(rs.getInt("temporadas"));
                serie.setEpisodios(rs.getInt("episodios"));
                contenido = serie;
                break;
                
            case "LIBRO":
                Libro libro = new Libro();
                libro.setId(rs.getInt("id"));
                libro.setTitulo(rs.getString("titulo"));
                libro.setAnio(rs.getInt("anio"));
                libro.setGenero(rs.getString("genero"));
                libro.setAutor(rs.getString("autor"));
                libro.setPaginas(rs.getInt("paginas"));
                contenido = libro;
                break;
                
            case "VIDEOJUEGO":
                VideoJuego videoJuego = new VideoJuego();
                videoJuego.setId(rs.getInt("id"));
                videoJuego.setTitulo(rs.getString("titulo"));
                videoJuego.setAnio(rs.getInt("anio"));
                videoJuego.setGenero(rs.getString("genero"));
                videoJuego.setPlataforma(rs.getString("plataforma"));
                videoJuego.setDesarrollador(rs.getString("desarrollador"));
                contenido = videoJuego;
                break;
        }
        
        return contenido;
    }
}
