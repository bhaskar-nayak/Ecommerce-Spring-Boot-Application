package com.springbootredux.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.springbootredux.dao.ProductDAO;
import com.springbootredux.model.Product;
import com.springbootredux.utils.Response;
@Service
public class ProductServiceImpl implements ProductService{
	
	@Autowired
	ProductDAO productDAO;
	
	@Override
	@Transactional
	public Response addProduct(Product product) {
		return productDAO.addProduct(product);
	}
	
	@Override
	public List<Product> list() {
		return productDAO.list();
	}
	
	@Override
	public Product getProduct(int id) {		
		return productDAO.getProduct(id);
	}
	
	@Override
	@Transactional
	public Response deleteProduct(int id) {
		return productDAO.deleteProduct(id);
	}

	@Override
	@Transactional
	public Response updateProduct(Product product) {
	return productDAO.updateProduct(product);
	}
}
