package com.odin.inventory;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
@WebMvcTest(InventoryController.class)
class InventoryControllerTest {
 @Autowired MockMvc mvc;
 @MockitoBean InventoryService service;
 @Test void rejectsInvalidAmount() throws Exception {
  mvc.perform(post("/api/products/KB-100/reserve").contentType("application/json").content("{\"amount\":0}")).andExpect(status().isBadRequest());
  verifyNoInteractions(service);
 }
 @Test void listsProducts() throws Exception {
  when(service.list()).thenReturn(java.util.List.of());
  mvc.perform(get("/api/products")).andExpect(status().isOk()).andExpect(content().json("[]"));
 }
}
