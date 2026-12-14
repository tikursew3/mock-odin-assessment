package com.odin.inventory;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
@RestController @RequestMapping("/api/products")
public class InventoryController {
 private final InventoryService service;
 public InventoryController(InventoryService service){
  this.service=service;
 }
 @GetMapping public List<Product> list(){
  return service.list();
 }
 @GetMapping("/{sku}") public Product get(@PathVariable String sku){
  return service.get(sku);
 }
 @PostMapping("/{sku}/reserve") public Product reserve(@PathVariable String sku,@Valid @RequestBody Reservation request){
  return service.reserve(sku,request.amount());
 }
 @GetMapping("/{sku}/value") public Map<String,BigDecimal> value(@PathVariable String sku){
  return Map.of("value",service.value(sku));
 }
 public record Reservation(@Positive(message = "Amount must be greater than zero")
                           int amount){

 }
}
