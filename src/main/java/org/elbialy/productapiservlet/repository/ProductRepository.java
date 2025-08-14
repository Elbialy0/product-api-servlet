package org.elbialy.productapiservlet.repository;


import org.elbialy.productapiservlet.model.Product;

import java.sql.SQLException;
import java.util.List;

public interface ProductRepository {
    List<Product> findAll() throws SQLException, ClassNotFoundException;
    void save(Product product) throws ClassNotFoundException;

    void delete(Integer integer);

    void update(Product product);

    Product findById(Integer id);

    List<Product> findAllByCategory(String category);
}
