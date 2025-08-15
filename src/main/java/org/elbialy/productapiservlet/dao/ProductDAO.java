package org.elbialy.productapiservlet.dao;

import org.elbialy.productapiservlet.model.Product;
import org.elbialy.productapiservlet.repository.ProductRepository;
import org.elbialy.productapiservlet.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductDAO implements ProductRepository {
    @Override
    public List<Product> findAll() throws SQLException, ClassNotFoundException {
        List<Product> products = new ArrayList<>();
        String sql = "SELECT * FROM product";
        try (Connection connection = DBConnection.getConnection()){
            Statement statement = connection.createStatement();
            ResultSet rs = statement.executeQuery(sql);
            while (rs.next()){
                Product product = new Product();
                product.setId(rs.getLong("id"));
                product.setName(rs.getString("name"));
                product.setCategory(rs.getString("category"));
                product.setQuantity(rs.getInt("quantity"));
                products.add(product);
            }
        } catch (SQLException ex){
            System.out.println("Failed");

        }
        return products;
    }
    @Override
    public void save(Product product) throws ClassNotFoundException {
        String query = "INSERT INTO product(name, category, quantity) VALUES(?, ?, ?)";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement stmt = connection.prepareStatement(query)) {

            stmt.setString(1, product.getName());       // set name
            stmt.setString(2, product.getCategory());   // set category
            stmt.setInt(3, product.getQuantity());      // set quantity

            stmt.executeUpdate(); // execute insert

            System.out.println("Product saved successfully!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void delete(Integer id) {
        String query = "DELETE FROM product WHERE id = ?";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(query);) {

           statement.setLong(1,id);
           int rowAffected = statement.executeUpdate();
            if (rowAffected > 0) {
                System.out.println("Deleted product with ID " + id);
            } else {
                System.out.println("No product found with ID " + id);
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void update(Product product) {

    }

    @Override
    public Product findById(Integer id) {
        Product product = new Product();
        String query = "SELECT * FROM product WHERE product.id= ?";
        try(Connection connection = DBConnection.getConnection();
        PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setLong(1,id);
            ResultSet result = statement.executeQuery();
            result.next();
            product.setQuantity(result.getInt("quantity"));
            product.setName(result.getString("name"));
            product.setCategory(result.getString("category"));

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return product;
    }

    @Override
    public List<Product> findAllByCategory(String category) {
        List<Product> products = new ArrayList<>();
        String query = "SELECT * FROM product WHERE product.category= ?";
        try(Connection connection = DBConnection.getConnection();
        PreparedStatement preparedStatement = connection.prepareStatement(query)) {
            preparedStatement.setString(1,category);
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()){
                products.add(new Product(resultSet.getLong("id"),resultSet.getString("name"),
                        resultSet.getString("category"),resultSet.getInt("quantity")));
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return products;
    }
}
