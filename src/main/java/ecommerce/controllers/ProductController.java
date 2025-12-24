package ecommerce.controllers;


import ecommerce.dto.ProductRequest;
import ecommerce.dto.ProductResponse;
import ecommerce.services.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RestController
@RequiredArgsConstructor
@RequestMapping("api/v1/products")
public class ProductController {
    private final ProductService productService;
    @PostMapping
    public ResponseEntity<ProductResponse> createProduct(
            @RequestBody ProductRequest productRequest) {

        ProductResponse response = productService.createProduct(productRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
     @PutMapping("/{id}")
    public  ResponseEntity<ProductResponse> updatedProduct(@PathVariable Long id, @RequestBody ProductRequest productRequest ){
        ProductResponse response = productService.updateProduct(id,productRequest);
        return  ResponseEntity.status(HttpStatus.CREATED).body(response);
     }
     @GetMapping
    public ResponseEntity<List<ProductResponse>> fetchProducts(){
      List<ProductResponse> response =  productService.getAll();
      return ResponseEntity.status(HttpStatus.OK).body(response);
     }

     @GetMapping("/{id}")
    public ResponseEntity<ProductResponse> getProductById(@PathVariable Long id){
       ProductResponse response =  productService.findProductById(id);
         return  ResponseEntity.status(HttpStatus.OK).body(response);
     }
     @GetMapping("/search")
     public ResponseEntity<List<ProductResponse>> searchProducts(@RequestParam String keyword) {
         List<ProductResponse> response = productService.searchProducts(keyword);
         return ResponseEntity.ok(response);
     }
 @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable Long id){
        productService.deleteProductById(id);
        return  ResponseEntity.status(HttpStatus.OK).body("Product deleted successfully");

 }
}
