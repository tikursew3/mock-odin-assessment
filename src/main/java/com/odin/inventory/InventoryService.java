package com.odin.inventory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.util.List;
@Service
public class InventoryService {
 private final ProductRepository repository;
 public InventoryService(ProductRepository repository){
  this.repository=repository;
 }
 public List<Product> list(){
  return repository.findAll();
 }
 public Product get(String sku){
  return repository.findBySku(sku).orElseThrow(()->new IllegalArgumentException("Unknown SKU"));
 }
 @Transactional
 public Product reserve(String sku, int amount) {
  if (amount <= 0) {
   throw new IllegalArgumentException(
           "Reservation amount must be greater than zero");
  }
  Product product = get(sku);
  if (amount > product.getQuantity()) {
   throw new IllegalStateException("Insufficient stock");
  }
  product.setQuantity(product.getQuantity() - amount);
  return repository.save(product);
 }
 public BigDecimal value(String sku){
  Product p=get(sku);
  return p.getPrice().multiply(BigDecimal.valueOf(p.getQuantity()));
 }
}
