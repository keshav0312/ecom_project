package com.ecom.productcatelog.services;

import com.ecom.productcatelog.model.Product;
import com.ecom.productcatelog.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    
    private  final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> getallProducts() {
      return   productRepository.findAll();
        
    }

    public List<Product> getProductByCategory(Long categoryId) {

        List<Product> products= productRepository.findByCategory_Id(categoryId);
        System.out.println(products);
        return  products;
    }
}
