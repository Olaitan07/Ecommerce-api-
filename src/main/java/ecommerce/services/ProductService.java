package ecommerce.services;

import ecommerce.data.models.Product;
import ecommerce.data.repositories.ProductRepository;
import ecommerce.data.repositories.UserRepository;
import ecommerce.dto.ProductRequest;
import ecommerce.dto.ProductResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProductService {
    private final ProductRepository productRepository;

    public ProductResponse createProduct(ProductRequest productRequest) {
        String name = productRequest.getName();
        Product product = new Product();
        product.setName(name);
        product.setCategory(productRequest.getCategory());
        product.setActive(productRequest.getActive());
        product.setDescription(productRequest.getDescription());
        product.setImageUrl(productRequest.getImageUrl());
        product.setPrice(productRequest.getPrice());
        product.setStockQuantity(Integer.parseInt(productRequest.getStockQuantity()));
        product.setActive(productRequest.getActive());
        Product savedProduct = productRepository.save(product);
        return toResponse(savedProduct);
    }

    private ProductResponse toResponse(Product product) {
        ProductResponse response = new ProductResponse();
        response.setId(product.getId());
        response.setName(product.getName());
        response.setDescription(product.getDescription());
        response.setPrice(product.getPrice());
        response.setStockQuantity(String.valueOf(product.getStockQuantity()));
        response.setCategory(product.getCategory());
        response.setImageUrl(product.getImageUrl());
        response.setActive(product.getActive());
        response.setCreatedAt(product.getCreatedAt());
        response.setUpdatedAt(product.getUpdatedAt());
        return response;
    }


    public List<ProductResponse> getAll() {
        List<Product> products = productRepository.findAll();
        List<ProductResponse> responseList = new ArrayList<>();

        for (Product product : products) { // Loop over actual products
            ProductResponse response = new ProductResponse();
            response.setId(product.getId());
            response.setName(product.getName());
            response.setPrice(product.getPrice());
            response.setStockQuantity(String.valueOf(product.getStockQuantity()));
            response.setCategory(product.getCategory());
            response.setDescription(product.getDescription());
            response.setImageUrl(product.getImageUrl());
            response.setActive(product.getActive());
            response.setCreatedAt(product.getCreatedAt());
            response.setUpdatedAt(product.getUpdatedAt());

            responseList.add(response);
        }

        return responseList;
    }

    public ProductResponse updateProduct(Long id, ProductRequest productRequest) {

        Product existingProduct = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        // Update entity
        existingProduct.setStockQuantity(Integer.parseInt(productRequest.getStockQuantity()));
        existingProduct.setPrice(productRequest.getPrice());
        existingProduct.setActive(productRequest.getActive());
        existingProduct.setImageUrl(productRequest.getImageUrl());
        existingProduct.setCategory(productRequest.getCategory());
        existingProduct.setName(productRequest.getName());
        existingProduct.setDescription(productRequest.getDescription());



        Product updatedProduct = productRepository.save(existingProduct);

        ProductResponse productResponse = new ProductResponse();
        productResponse.setId(updatedProduct.getId());
        productResponse.setStockQuantity(String.valueOf(updatedProduct.getStockQuantity()));
        productResponse.setPrice(updatedProduct.getPrice());
        productResponse.setActive(updatedProduct.getActive());
        productResponse.setCategory(updatedProduct.getCategory());
        productResponse.setName(updatedProduct.getName());
        productResponse.setImageUrl(updatedProduct.getImageUrl());
        productResponse.setDescription(updatedProduct.getDescription());
        productResponse.setCreatedAt(updatedProduct.getCreatedAt());
        productResponse.setUpdatedAt(updatedProduct.getUpdatedAt());

        return productResponse;
    }

    // get product by id

    public ProductResponse findProductById(Long id){
        Product product =  productRepository.findById(id).orElseThrow(() -> new RuntimeException("product not found"));
        ProductResponse response = new ProductResponse();
        response.setId(product.getId());
        response.setName(product.getName());
        response.setDescription(product.getDescription());
        response.setPrice(product.getPrice());
        response.setStockQuantity(String.valueOf(product.getStockQuantity()));
        response.setCategory(product.getCategory());
        response.setImageUrl(product.getImageUrl());
        response.setActive(product.getActive());
        response.setCreatedAt(product.getCreatedAt());
        response.setUpdatedAt(product.getUpdatedAt());
        return  response;


    }
    // search product
    public  List<ProductResponse> searchProducts(String keyword){
        List<Product> products = productRepository.findByNameContainingIgnoreCase(keyword);
        List<ProductResponse> responseList = new ArrayList<>();
        for (Product product : products){
            ProductResponse response = new ProductResponse();
            response.setId(product.getId());
            response.setName(product.getName());
            response.setDescription(product.getDescription());
            response.setImageUrl(product.getImageUrl());
            response.setActive(product.getActive());
            response.setCreatedAt(product.getCreatedAt());
            response.setUpdatedAt(product.getUpdatedAt());

            responseList.add(response);


        }
        return responseList;
    }

    //delete product
    public void deleteProductById(Long id){
       Product product = productRepository.findById(id).orElseThrow (()-> new RuntimeException("Product not found"));
       productRepository.delete(product);
    }



}
