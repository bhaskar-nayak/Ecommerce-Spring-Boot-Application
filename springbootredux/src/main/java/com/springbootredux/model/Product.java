package com.springbootredux.model;

import java.util.List;
import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Table;

@Entity
@Table(name ="products")
public class Product {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column
    private String name;

    @Column
    
    private int price;

    @Column
    private double rating;

    @Column
    private String description;
    @Lob
    @Column(name = "image_data", columnDefinition="LONGBLOB")
    private byte[] imgSrc; // For the main image as byte array

    @ElementCollection
    @CollectionTable(name = "thumbnails", joinColumns = @JoinColumn(name = "product_id"))
    @Column(name = "thumbnail", columnDefinition="LONGBLOB")
    private List<byte[]> thumbnailImgs; // For thumbnails as list of byte arrays

    @ElementCollection
    @CollectionTable(name = "sizes", joinColumns = @JoinColumn(name = "product_id"))
    @Column(name = "size")
    private List<String> size; // For sizes as list of strings

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getPrice() {
		return price;
	}

	public void setPrice(int price) {
		this.price = price;
	}

	public double getRating() {
		return rating;
	}

	public void setRating(double rating) {
		this.rating = rating;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public byte[] getImgSrc() {
		return imgSrc;
	}

	public void setImgSrc(byte[] imgSrc) {
		this.imgSrc = imgSrc;
	}

	public List<byte[]> getThumbnailImgs() {
		return thumbnailImgs;
	}

	public void setThumbnailImgs(List<byte[]> thumbnailImgs) {
		this.thumbnailImgs = thumbnailImgs;
	}

	public List<String> getSize() {
		return size;
	}

	public void setSize(List<String> size) {
		this.size = size;
	}
    }