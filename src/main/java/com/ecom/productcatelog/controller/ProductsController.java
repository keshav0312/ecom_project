package com.ecom.productcatelog.controller;


import com.ecom.productcatelog.model.Product;
import com.ecom.productcatelog.services.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
@CrossOrigin(origins = "http://localhost:5173")
public class ProductsController {

    private final  ProductService productService;

    public ProductsController(ProductService productService) {
        this.productService = productService;
    }


    @GetMapping
    public List<Product> getAllProducts()
    {
        List<Product> products=  productService.getallProducts();
        System.out.println(products);
        return  products;
    }

    @GetMapping("/{Id}")
    public List<Product> getProductbyCategory(@PathVariable Long Id)
    {
        System.out.println(Id);
        return  productService.getProductByCategory(Id);
    }
}
