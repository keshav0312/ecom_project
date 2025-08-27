package com.ecom.productcatelog.config;

import com.ecom.productcatelog.model.Category;
import com.ecom.productcatelog.model.Product;
import com.ecom.productcatelog.repository.CategoryRepository;
import com.ecom.productcatelog.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;

@Component
public class DataSeeder implements CommandLineRunner {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    public DataSeeder(ProductRepository productRepository, CategoryRepository categoryRepository) {
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        productRepository.deleteAll();
        categoryRepository.deleteAll();

        // ✅ Create categories
        Category electronics = new Category(); electronics.setName("Electronics");
        Category books = new Category(); books.setName("Books");
        Category clothing = new Category(); clothing.setName("Clothing");
        Category shoes = new Category(); shoes.setName("Shoes");
        Category home = new Category(); home.setName("Home Appliances");
        Category toys = new Category(); toys.setName("Toys");
        Category sports = new Category(); sports.setName("Sports");
        Category beauty = new Category(); beauty.setName("Beauty");
        Category groceries = new Category(); groceries.setName("Groceries");
        Category furniture = new Category(); furniture.setName("Furniture");

        List<Category> categories = Arrays.asList(
                electronics, books, clothing, shoes, home, toys,
                sports, beauty, groceries, furniture
        );

        categoryRepository.saveAll(categories); // ✅ save in one go

        // ✅ Create products
        Product p1 = new Product();
        p1.setName("iPhone 14");
        p1.setPrice(999.99);
        p1.setDescription("Latest Apple iPhone");
        p1.setImage_url("https://images.unsplash.com/photo-1661961112951-79d1d7f45c90");
        p1.setCategory(electronics);

        Product p2 = new Product();
        p2.setName("Samsung Galaxy S23");
        p2.setPrice(899.99);
        p2.setDescription("Samsung flagship phone");
        p2.setImage_url("https://images.unsplash.com/photo-1511707171634-5f897ff02aa9");
        p2.setCategory(electronics);

        Product p3 = new Product();
        p3.setName("Pragmatic Programmer");
        p3.setPrice(39.99);
        p3.setDescription("Best practices for developers");
        p3.setImage_url("https://images.unsplash.com/photo-1524995997946-a1c2e315a42f");
        p3.setCategory(books);

        Product p4 = new Product();
        p4.setName("Nike Air Max");
        p4.setPrice(120.00);
        p4.setDescription("Comfortable running shoes");
        p4.setImage_url("https://images.unsplash.com/photo-1600180758895-4f84e1a4d1f0");
        p4.setCategory(shoes);

        Product p5 = new Product();
        p5.setName("Levi’s Jacket");
        p5.setPrice(89.99);
        p5.setDescription("Stylish denim jacket");
        p5.setImage_url("https://images.unsplash.com/photo-1541099649105-f69ad21f3246");
        p5.setCategory(clothing);

        Product p6 = new Product();
        p6.setName("LG Washing Machine");
        p6.setPrice(450.00);
        p6.setDescription("Automatic washing machine");
        p6.setImage_url("https://images.unsplash.com/photo-1581574203174-030b8d7d7998");
        p6.setCategory(home);

        Product p7 = new Product();
        p7.setName("Teddy Bear");
        p7.setPrice(25.99);
        p7.setDescription("Soft teddy bear for kids");
        p7.setImage_url("https://images.unsplash.com/photo-1611911818422-1cba25e9f4e6");
        p7.setCategory(toys);

        Product p8 = new Product();
        p8.setName("Adidas Football");
        p8.setPrice(50.00);
        p8.setDescription("Professional football for sports");
        p8.setImage_url("https://images.unsplash.com/photo-1604948501466-3e9463f6a9bb");
        p8.setCategory(sports);

        Product p9 = new Product();
        p9.setName("L’Oreal Lipstick");
        p9.setPrice(19.99);
        p9.setDescription("Long-lasting matte lipstick");
        p9.setImage_url("https://images.unsplash.com/photo-1617137968427-85924d9029c6");
        p9.setCategory(beauty);

        Product p10 = new Product();
        p10.setName("Office Chair");
        p10.setPrice(150.00);
        p10.setDescription("Ergonomic office chair");
        p10.setImage_url("https://images.unsplash.com/photo-1586023492125-27b2c045efd7");
        p10.setCategory(furniture);

        List<Product> products = Arrays.asList(
                p1, p2, p3, p4, p5, p6, p7, p8, p9, p10
        );

        productRepository.saveAll(products); // ✅ save in one go
    }
}
