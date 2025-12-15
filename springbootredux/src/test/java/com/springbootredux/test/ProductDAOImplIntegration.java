package com.springbootredux.test;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import com.springbootredux.dao.ProductDAOImpl;
import com.springbootredux.model.Product;
import com.springbootredux.utils.Response;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@DataJpaTest
public class ProductDAOImplIntegration {
	@Autowired
    private EntityManager entityManager;
	@Autowired
    private ProductDAOImpl productDAO;

    @Test
    void testAddAndGetProduct() {

        Product product = new Product();
        product.setName("Test Product");
        product.setPrice(100);

        Response response = productDAO.addProduct(product);
        assertTrue(response.getOperation());

        List<Product> products = productDAO.list();
        assertFalse(products.isEmpty());
        assertEquals("Test Product", products.get(0).getName());
    }
}

