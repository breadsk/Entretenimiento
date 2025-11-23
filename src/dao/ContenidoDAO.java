/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package dao;

import model.Contenido;
import java.util.List;
/**
 *
 * @author nikom
 */
public interface ContenidoDAO {
    boolean guardarContenido(Contenido contenido) throws Exception; // ok
    boolean actualizarContenido(Contenido contenido) throws Exception; // ok 
    boolean eliminarContenido(int id) throws Exception; // ok
    Contenido buscarPorId(int id) throws Exception; // ok
    List<Contenido> obtenerTodos(); // ok 
    
    //Operaciones especificas
    List<Contenido> buscarPorTitulo(String titulo) throws Exception; // ok
    List<Contenido> buscarPorTipo(String tipo) throws Exception; // ok
    List<Contenido> buscarPorGenero(String genero) throws Exception;
}
