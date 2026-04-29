/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.productspojo;

import com.mongodb.MongoException;
import config.MongoClientProvider;
import daos.IProductoDAO;
import daos.ProductoDAO;
import models.Producto;
import org.bson.types.ObjectId;

/**
 *
 * @author marki
 */
public class ProductsPojo {

    public static void main(String[] args) {
        try {
            // 1. Inicializar conexión (Singleton)
            MongoClientProvider.INSTANCE.init();

            // 2. Instancia del DAO
            IProductoDAO dao = new ProductoDAO();

            // CREATE
            Producto producto = new Producto();
            producto.setNombre("Laptop Gamer");
            producto.setPrecio(25000);
            producto.setStock(10);

            ObjectId idCreado = dao.create(producto);
            System.out.println("Producto creado con ID: " + idCreado);

            // READ (por ID)
            var productoDB = dao.findById(idCreado);

            productoDB.ifPresentOrElse(
                p -> System.out.println("Producto encontrado: " + p.getNombre()),
                () -> System.out.println("Producto no encontrado")
            );

            // UPDATE
            producto.setId(idCreado);
            producto.setPrecio(22000);
            producto.setStock(8);

            boolean actualizado = dao.update(producto);
            System.out.println("Producto actualizado: " + actualizado);

            // LIST ALL
            System.out.println("\nLista de productos:");
            dao.findAll(10).forEach(p ->
                System.out.println("- " + p.getNombre() + " | $" + p.getPrecio())
            );

            // DELETE BY ID
            boolean eliminado = dao.deleteById(idCreado);
            System.out.println("Producto eliminado: " + eliminado);

        } catch (MongoException e) {
            System.err.println("Error MongoDB: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Error general: " + e.getMessage());
        }   
    }
}
