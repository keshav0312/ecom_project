package com.ecom.productcatelog.model;


import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private double price;
    private String description;
    private  String name;
    private  String image_url;

    @ManyToOne
    @JoinColumn(name = "category_id")
    @ToString.Exclude
//    @JsonBackReference
    private  Category category;

}
