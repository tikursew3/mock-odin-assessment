package com.odin.inventory;
import jakarta.persistence.*;
import java.math.BigDecimal;
@Entity @Table(name="products")
public class Product {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false,unique=true) private String sku;
 @Column(nullable=false) private String name;
 @Column(nullable=false,precision=12,scale=2) private BigDecimal price;
 @Column(name = "stock_count", nullable=false) private int quantity;
 protected Product() {}
 public Product(String sku,String name,BigDecimal price,int quantity){
  this.sku=sku;this.name=name;this.price=price;this.quantity=quantity;
 }
 public Long getId(){
  return id;
 }
 public String getSku(){
  return sku;
 }
 public String getName(){
  return name;
 }
 public BigDecimal getPrice(){
  return price;
 }
 public int getQuantity(){
  return quantity;
 }
 public void setQuantity(int quantity){
  this.quantity=quantity;
 }
}
