package org.elbialy.productapiservlet.servlet;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.elbialy.productapiservlet.model.Product;
import org.elbialy.productapiservlet.service.ProductService;

import java.io.IOException;

@WebServlet("/products-2")
public class ProductServlet2 extends HttpServlet {
    ProductService productService = new ProductService();
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Product product = productService.getById(Integer.valueOf(req.getParameter("id")));
        resp.setContentType("application/json");
        resp.setCharacterEncoding("UTF-8");

        ObjectMapper mapper = new ObjectMapper();
        mapper.writeValue(resp.getWriter(), product);
    }
}
