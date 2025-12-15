package com.springbootredux.dao;

import java.util.List;

import com.springbootredux.model.Product;
import com.springbootredux.utils.Response;

public interface ProductDAO {
	public Response addProduct(Product product);
	public List<Product> list();
	public Product getProduct(int id);
	public Response deleteProduct(int id);
    public Response updateProduct(Product product);
    
}
