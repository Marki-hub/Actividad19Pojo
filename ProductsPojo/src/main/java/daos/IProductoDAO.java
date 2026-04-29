/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package daos;

import java.util.List;
import java.util.Optional;
import models.Producto;
import org.bson.types.ObjectId;

/**
 *
 * @author marki
 */
public interface IProductoDAO {
    ObjectId create(Producto entity);
    
    Optional<Producto> findById(ObjectId _id);
    
    List<Producto> findAll(int limit);
    
    boolean update(Producto entity);
    
    boolean deleteById(ObjectId _id);
    
    long deleteAll();
    
    List<Producto> findByNombre(String nombre);
    
    List<Producto> findByCategoria(String Categoria);
}
