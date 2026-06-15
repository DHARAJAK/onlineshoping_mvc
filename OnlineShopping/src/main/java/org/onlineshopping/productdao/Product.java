package org.onlineshopping.productdao;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "products")
public class Product {

	@Id
	@Column(name = "productId")
	Integer productId;

	@Column(name = "categoryId")
	Integer categoryId;

	@Column(name = "productName")
	String productName;

	@Column(name = "productDescription")
	String productDescription;

	@Column(name = "productImageUrl")
	String productImageUrl;

	@Column(name = "productPrice")
	Float productPrice;

	public Integer getProductId() {
		return productId;
	}

	public void setProductId(Integer productId) {
		this.productId = productId;
	}

	public Integer getCategoryId() {
		return categoryId;
	}

	public void setCategoryId(Integer categoryId) {
		this.categoryId = categoryId;
	}

	public String getProductName() {
		return productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}

	public String getProductDescription() {
		return productDescription;
	}

	public void setProductDescription(String productDescription) {
		this.productDescription = productDescription;
	}

	public String getProductImageUrl() {
		return productImageUrl;
	}

	public void setProductImageUrl(String productImageUrl) {
		this.productImageUrl = productImageUrl;
	}

	public Float getProductPrice() {
		return productPrice;
	}

	public void setProductPrice(Float productPrice) {
		this.productPrice = productPrice;
	}

	@Override
	public String toString() {
		return "Product [productId=" + productId + ", categoryId=" + categoryId + ", productName=" + productName
				+ ", productDescription=" + productDescription + ", productImageUrl=" + productImageUrl
				+ ", productPrice=" + productPrice + "]";
	}

	public Product() {
		super();
	}

	public Product(Integer productId, Integer categoryId, String productName, String productDescription,
			String productImageUrl, Float productPrice) {
		super();
		this.productId = productId;
		this.categoryId = categoryId;
		this.productName = productName;
		this.productDescription = productDescription;
		this.productImageUrl = productImageUrl;
		this.productPrice = productPrice;
	}

}
