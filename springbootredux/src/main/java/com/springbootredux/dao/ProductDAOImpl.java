package com.springbootredux.dao;

import java.util.List;

import org.springframework.stereotype.Repository;
import com.springbootredux.model.Product;
import com.springbootredux.utils.Response;

import ch.qos.logback.core.ConsoleAppender;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
@Repository
public class ProductDAOImpl implements ProductDAO{
	
	 private static final Logger logger = LoggerFactory.getLogger(ProductDAOImpl.class);
	 
	@PersistenceContext
    private EntityManager entityManager;
	
	@Override
	public Response addProduct(Product product) {
		Response response = new Response();

        try {
            entityManager.persist(product);
            logger.info("product persisted: {}", product);
            response.setMessage("Adding Products Success");
            response.setOperation(true);
            response.setStatusCode(201);
        } catch (Exception e) {
        	logger.error("Error occured while adding product");
            response.setMessage("Adding Products failed");
            response.setOperation(false);
            response.setStatusCode(500);           
        }

        return response;
}

	@Override
	public List<Product> list() {
		logger.info("Fetching all products");
		//we are fetching the product data from db and store in resultstSet
		return entityManager.createQuery("Select p FROM Product p", Product.class).getResultList();
	}

	@Override
	public Product getProduct(int id) {
	
		return entityManager.find(Product.class, id);
	}

	public Response deleteProduct(int id) {
        Response response = new Response();
        try {
            Product product = entityManager.find(Product.class, id);
            entityManager.remove(product);
            response.setMessage("Delete successful");
            response.setOperation(true);
            response.setStatusCode(200);
        } catch (Exception e) {
            response.setMessage("Delete failed: " + e.getMessage());
            response.setOperation(false);
            response.setStatusCode(500);
        }
        return response;
    }

	@Override
	public Response updateProduct(Product product) {
        Response response = new Response();
        try {
            entityManager.merge(product);
            response.setMessage("Update successful");
            response.setOperation(true);
            response.setStatusCode(200);
        } catch (Exception e) {
            response.setMessage("Update failed: " + e.getMessage());
            response.setOperation(false);
            response.setStatusCode(500);
        }
        return response;
    }
}
