package com.springbootredux.controller;


import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;


import com.springbootredux.model.Product;
import com.springbootredux.service.ProductService;
import com.springbootredux.utils.Response;

//@CrossOrigin(origins = "http://localhost:3000")
@RestController
public class ProductContoller {
	    @Autowired
	    ProductService productService;
	    ResponseEntity responseObject = null;
	    @PostMapping("/addsproduct")
	    public ResponseEntity<Response> addProduct(@ModelAttribute Product product,
	                                               @RequestParam("image") MultipartFile imageFile,
	                                               @RequestParam("thumbnails") List<MultipartFile> thumbnailFiles,
	                                               @RequestParam("sizes") List<String> sizes) {
	        try {
	            // Convert main image to byte array
	            product.setImgSrc(imageFile.getBytes());

	            // Convert thumbnails to byte arrays and add to product
	            List<byte[]> thumbnails = new ArrayList<>();
	            for (MultipartFile thumbnailFile : thumbnailFiles) {
	                thumbnails.add(thumbnailFile.getBytes());
	            }
	            product.setThumbnailImgs(thumbnails);

	            // Set sizes
	            product.setSize(sizes);

	            // Add product using product service
	            Response response = productService.addProduct(product);
	            return new ResponseEntity(response, response.getOperation() ? HttpStatus.CREATED : HttpStatus.BAD_REQUEST);
	        } catch (IOException e) {
	            Response response = new Response();
	            response.setMessage("Error uploading image, thumbnails, or sizes.");
	            response.setOperation(false);
	            response.setStatusCode(500);
	            return new ResponseEntity(response, HttpStatus.INTERNAL_SERVER_ERROR);
	        }
	    }
	    @GetMapping("/listproducts")
	    public ResponseEntity<List<Product>> getProduct() {
	        try {
	            List<Product> product = productService.list();
	            return new ResponseEntity(product, HttpStatus.OK);
	        } catch (Exception exception) {
	            Response response = new Response();
	            response.setMessage(exception.getMessage());
	            response.setOperation(false);
	            response.setStatusCode(500);
	            return new ResponseEntity(response, HttpStatus.INTERNAL_SERVER_ERROR);
	        }
	    }
	    @GetMapping("/product/{id}")
	    public ResponseEntity getProduct(@PathVariable int id) {
	        try {
	            Product product = productService.getProduct(id);
	            responseObject = new ResponseEntity<>(product, HttpStatus.OK);
	        } catch (Exception exception) {
	            Response response = new Response();
	            response.setMessage(exception.getMessage());
	            response.setOperation(false);
	            response.setStatusCode(500);
	            System.out.println(exception);
	            responseObject = new ResponseEntity<>(response, HttpStatus.OK);
	        }
	        return responseObject;
	    }
	    
	    @DeleteMapping("/product/{id}")
	    public ResponseEntity deleteProduct(@PathVariable int id) {
	        try {
	            Response response = productService.deleteProduct(id);
	            responseObject = new ResponseEntity<>(response, response.getOperation() ? HttpStatus.OK : HttpStatus.BAD_REQUEST);
	        } catch (Exception exception) {
	            Response response = new Response();
	            response.setMessage(exception.getMessage());
	            response.setOperation(false);
	            response.setStatusCode(500);
	            System.out.println(exception);
	            responseObject = new ResponseEntity<>(response, HttpStatus.OK);
	        }
	        return responseObject;
	    }
	    @PutMapping("/update")
	    public ResponseEntity updateProduct(
	    		        @ModelAttribute Product product,
                        @RequestParam("image") MultipartFile imageFile,
                        @RequestParam("thumbnails") List<MultipartFile> thumbnailFiles,
                        @RequestParam("sizes") List<String> sizes) {
	        
	        try {

	            // Handle image file if present
	            if (imageFile != null && !imageFile.isEmpty()) {
	                product.setImgSrc(imageFile.getBytes());
	            }

	            // Handle thumbnails if present
	            if (thumbnailFiles != null && !thumbnailFiles.isEmpty()) {
	                List<byte[]> thumbnails = new ArrayList<>();
	                for (MultipartFile thumbnailFile : thumbnailFiles) {
	                    if (!thumbnailFile.isEmpty()) {
	                        thumbnails.add(thumbnailFile.getBytes());
	                    }
	                }
	                product.setThumbnailImgs(thumbnails);
	            }

	            // Set sizes if present
	            if (sizes != null && !sizes.isEmpty()) {
	                product.setSize(sizes);
	            }

	            // Call the service to update the product
	            Response response = productService.updateProduct(product);
	            return new ResponseEntity<>(response, response.getOperation() ? HttpStatus.OK : HttpStatus.BAD_REQUEST);
	        } catch (IOException e) {
	            Response response = new Response();
	            response.setMessage("Error processing files or request data.");
	            response.setOperation(false);
	            response.setStatusCode(HttpStatus.INTERNAL_SERVER_ERROR.value());
	            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
	        }
	    }

	}