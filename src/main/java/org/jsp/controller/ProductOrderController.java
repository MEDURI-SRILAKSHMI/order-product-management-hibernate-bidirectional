package org.jsp.controller;

import java.util.ArrayList;
import java.util.List;

import org.jsp.dao.ProductOrderDao;
import org.jsp.dto.Orderr;
import org.jsp.dto.Product;

public class ProductOrderController {

    public static void main(String[] args) {

        ProductOrderDao dao = new ProductOrderDao();

        // Create Order
        Orderr order = new Orderr();
        order.setId(1219);
        order.setOrderName("Dharma Store");
        order.setModeOfPayment("Credit Card");
        order.setTotalCost(120000);

        // Create Products
        Product product1 = new Product();
        product1.setId(301);
        product1.setName("Android Mobile");
        product1.setType("Electronics Device");
        product1.setCost(60000);

        Product product2 = new Product();
        product2.setId(302);
        product2.setName("ZARA Shirt");
        product2.setType("Clothing");
        product2.setCost(60000);

        // Set relationship (VERY IMPORTANT in Bidirectional)
        product1.setOrder(order);
        product2.setOrder(order);

        List<Product> products = new ArrayList<>();
        products.add(product1);
        products.add(product2);

        order.setProducts(products);

        // Save Order (Cascade will save Products)
        dao.saveOrder(order);

        // Fetch Order
        dao.findOrderById(1219);

        // Fetch Product
        dao.findProductById(301);

    }
}