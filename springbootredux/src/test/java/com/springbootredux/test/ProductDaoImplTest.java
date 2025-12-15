package com.springbootredux.test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;
import com.springbootredux.utils.Response;
import com.springbootredux.dao.ProductDAOImpl;
import com.springbootredux.model.Product;

import jakarta.persistence.EntityManager;

@ExtendWith(MockitoExtension.class)
public class ProductDaoImplTest {
	@InjectMocks
	private ProductDAOImpl productDao;
	
	@Mock
	private EntityManager entityManager;
	
	private Product product;
	
	@BeforeEach
	void setUp() {
		MockitoAnnotations.openMocks(this);
		product = new Product();
		product.setId(1);
		product.setName(" Nike Product");
		product.setPrice(140);
	}
	@Test
	public void testAddProduct() {
		Response response = productDao.addProduct(product);
		//verify the entity manager saving the product 
		verify(entityManager, times(1)).persist(product);
		//ensuring the reponse 
		assertTrue(response.getOperation());
		assertEquals(201, response.getStatusCode());
	}
	@Test
	public void testGetProductById() {
		when(entityManager.find(Product.class, 1)).thenReturn(product);
		//checking if productdao fetch id
		Product result = productDao.getProduct(1);
		//ensure entityManager find the method called 
		verify(entityManager).find(Product.class, 1);
		//checking product id is notnull
		assertNotNull(result);
		//This checks that the name in the returned product matches the name of the original one
		assertEquals(product.getName(), result.getName());
	}
	@Test
	public void testDeleteProduct() {
		when(entityManager.find(Product.class, 1)).thenReturn(product);
		//checking if product is fetched
		Response response = productDao.deleteProduct(1);
		//verify if entity manager find the method delete it
		verify(entityManager).remove(product);
		assertTrue(response.getOperation());
		assertEquals(200, response.getStatusCode());
	}
	@Test
	public void testUpdateProduct() {
		Response response =productDao.updateProduct(product);
		verify(entityManager).merge(product);
		assertTrue(response.getOperation());
		assertEquals(200, response.getStatusCode());
	}
}
