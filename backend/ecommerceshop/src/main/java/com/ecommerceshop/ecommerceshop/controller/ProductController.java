package com.ecommerceshop.ecommerceshop.controller;

import com.ecommerceshop.ecommerceshop.exception.ProductException;
import com.ecommerceshop.ecommerceshop.model.Product;
import com.ecommerceshop.ecommerceshop.model.Size;
import com.ecommerceshop.ecommerceshop.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:3000", allowedHeaders = "*")

public class ProductController {

    @Autowired
    ProductService productService;

    @GetMapping("/products")
    public ResponseEntity<Page<Product>> findProductByCategoryHandler(
            @RequestParam(defaultValue = "") String category,
            @RequestParam(defaultValue = "") List<String> color,
            @RequestParam(defaultValue = "") List<String> size,
            @RequestParam(defaultValue = "0") Integer minPrice,
            @RequestParam(defaultValue = "100000") Integer maxPrice,
            @RequestParam(defaultValue = "0") Integer minDiscount,
            @RequestParam(defaultValue = "price_low") String sort,
            @RequestParam(defaultValue = "") String stock,
            @RequestParam(defaultValue = "0") Integer pageNumber,
            @RequestParam(defaultValue = "5") Integer pageSize
    ) throws ProductException {
        Page<Product> res = productService.getAllProduct(
                category, color, size, minPrice, maxPrice, minDiscount,
                sort, stock, pageNumber, pageSize);

      
        System.out.println("Total products fetched: " + res.getContent().size());


        return new ResponseEntity<>(res, HttpStatus.ACCEPTED);
    }


    @GetMapping("/search")
    public ResponseEntity<List<Product>> searchProductHandler(@RequestParam String query) throws ProductException {
        List<Product> products = productService.searchProduct(query);
        return new ResponseEntity<>(products, HttpStatus.OK);
    }


    @GetMapping("/products/id/{productId}")
    public ResponseEntity<Product> findProductByIdHandler(@PathVariable Long productId) throws ProductException {
        System.out.println("product id " + productId);
        Product product=productService.findProductById(productId);
        System.out.println("product " + product);
        return new ResponseEntity<>(product,HttpStatus.ACCEPTED);
    }



    @GetMapping("/search/navbar")
    public ResponseEntity<List<Product>> searchProductsForNavbar(
            @RequestParam String query
    ) throws ProductException {

        List<Product> products =
                productService.searchProductsForNavbar(query);

        return new ResponseEntity<>(products, HttpStatus.OK);
    }

}
