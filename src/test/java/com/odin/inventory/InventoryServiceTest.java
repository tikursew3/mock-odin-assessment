package com.odin.inventory;
import org.junit.jupiter.api.*;
import java.math.BigDecimal;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
class InventoryServiceTest {
 ProductRepository repo; InventoryService service; Product product;
 @BeforeEach void setup(){
  repo=mock(ProductRepository.class);
  service=new InventoryService(repo);
  product=new Product("KB-100","Keyboard",new BigDecimal("49.99"),10);when(repo.findBySku("KB-100")).thenReturn(Optional.of(product));
  when(repo.save(any(Product.class))).thenAnswer(i->i.getArgument(0));
 }
 @Test void reservesStock(){
  assertEquals(7,service.reserve("KB-100",3).getQuantity());
 }
 @Test void permitsExactStock(){
  assertEquals(0,service.reserve("KB-100",10).getQuantity());
 }
 @Test void rejectsOversell(){
  assertThrows(IllegalStateException.class,()->service.reserve("KB-100",11));verify(repo,never()).save(any());
 }
 @Test void rejectsZero(){
  assertThrows(IllegalArgumentException.class,()->service.reserve("KB-100",0));verify(repo,never()).save(any());
 }
 @Test void rejectsNegative(){
  assertThrows(IllegalArgumentException.class,()->service.reserve("KB-100",-2));verify(repo,never()).save(any());
 }
 @Test void calculatesValue(){
  assertEquals(0,new BigDecimal("499.90").compareTo(service.value("KB-100")));
 }
}
