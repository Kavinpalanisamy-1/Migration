package com.example.Migration.model;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import camundajar.impl.scala.math.BigDecimal;

@Entity
@Table(name = "order_item")
public class OrderItem {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  private Long productId;        // original product
  private String productName;    // laptop, shoes...
  private BigDecimal price;

  
  
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "order_id")
  private Order order;
  // getters/setters



public Long getId() {
	return id;
}



public void setId(Long id) {
	this.id = id;
}



public Long getProductId() {
	return productId;
}



public void setProductId(Long productId) {
	this.productId = productId;
}



public String getProductName() {
	return productName;
}



public void setProductName(String productName) {
	this.productName = productName;
}



public BigDecimal getPrice() {
	return price;
}



public void setPrice(BigDecimal price) {
	this.price = price;
}



public Order getOrder() {
	return order;
}



public void setOrder(Order order) {
	this.order = order;
}
}

