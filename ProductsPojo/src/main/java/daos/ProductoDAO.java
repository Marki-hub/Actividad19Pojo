/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package daos;

import com.mongodb.MongoException;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Updates;
import com.mongodb.client.result.DeleteResult;
import config.MongoClientProvider;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import models.Producto;
import org.bson.types.ObjectId;

/**
 *
 * @author marki
 */
public class ProductoDAO  implements IProductoDAO{
    
    private final MongoCollection<Producto> col;

    public ProductoDAO() {
        this.col = MongoClientProvider.INSTANCE.getCollection("productos", Producto.class);;
    }
    
    

    @Override
    public ObjectId create(Producto entity) {
        try{
            if(entity.getId() == null){
                entity.setId(new ObjectId());
                entity.setCreatedAt(Instant.now());
                col.insertOne(entity);
                return entity.getId();
            }
        }catch(MongoException e){
            throw new MongoException("No se logró insertar el producto");
        }
        return entity.getId();
    }

    @Override
    public Optional<Producto> findById(ObjectId _id) {
        try {
            Producto producto = col.find(Filters.eq("_id", _id)).first();
            return Optional.ofNullable(producto);
        } catch (MongoException e) {
            throw new MongoException("Error al buscar producto por ID");
        }
    }

    @Override
    public List<Producto> findAll(int limit) {
       try{
           return col.find().into(new ArrayList<>());
       }catch(MongoException e){
          throw new MongoException("Error al buscar los productos"); 
       }
    }

    @Override
    public boolean update(Producto entity) {
        try {
            entity.setUpdatedAt(Instant.now());

            var result = col.updateOne(
                Filters.eq("_id", entity.getId()),
                Updates.combine(
                    Updates.set("nombre", entity.getNombre()),
                    Updates.set("precio", entity.getPrecio()),
                    Updates.set("stock", entity.getStock()),
                    Updates.set("proveedor", entity.getProveedor()),
                    Updates.set("telefono", entity.getTelefono()),
                    Updates.set("actualizado_en", entity.getUpdatedAt())
                )
            );

            if (result.getMatchedCount() == 0) {
                throw new MongoException("No se encontró el producto para actualizar");
            }

            return result.getModifiedCount() > 0;

        } catch (MongoException e) {
            throw new MongoException("Error al actualizar el producto");
        }
    }

    @Override
    public boolean deleteById(ObjectId _id) {
         try{
            var result = col.deleteOne(Filters.eq("_id", _id));
            if(result.getDeletedCount() == 0){
                throw new MongoException("No se logró eliminar el producto");
            }
        }catch(MongoException e){
            throw new MongoException("No se logró eliminar usuario");
        }
        return true;
    }

    @Override
    public long deleteAll() {
        try {
            DeleteResult result = col.deleteMany(Filters.empty());
            return result.getDeletedCount();
        } catch (MongoException e) {
            throw new MongoException("Error al eliminar todos los productos");
        }
    }

    @Override
    public List<Producto> findByNombre(String nombre) {
        try {
            return col.find(Filters.eq("nombre", nombre))
                    .into(new ArrayList<>());
        } catch (MongoException e) {
            throw new MongoException("Error al buscar por nombre");
        }
    }

    @Override
    public List<Producto> findByCategoria(String categoria) {
         try {
            return col.find(Filters.eq("categoria", categoria))
                    .into(new ArrayList<>());
        } catch (MongoException e) {
            throw new MongoException("Error al buscar por categoría");
        }
    } 
}
