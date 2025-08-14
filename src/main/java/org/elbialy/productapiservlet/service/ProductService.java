package org.elbialy.productapiservlet.service;

import org.elbialy.productapiservlet.dao.ProductDAO;
import org.elbialy.productapiservlet.model.Product;
import org.elbialy.productapiservlet.repository.ProductRepository;

import java.sql.SQLException;
import java.util.List;

public class ProductService {
    ProductRepository repository = new ProductDAO();
   public List<Product> findAll() throws SQLException, ClassNotFoundException {
       return repository.findAll();
   }
   public void save(Product product) throws ClassNotFoundException {
       repository.save(product);
   }

    public void delete(Integer integer) {
       repository.delete(integer);
    }

    public void update(Product product) {
       repository.update(product);
    }

    public Product getById(Integer id) {
       return repository.findById(id);
    }

    public List<Product> findByCategory(String category) {
       return repository.findAllByCategory(category);
    }
}
