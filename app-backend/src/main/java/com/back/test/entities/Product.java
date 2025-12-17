package com.back.test.entities;

import java.util.List;

import com.back.test.dto.ProductDto;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private int price;

    @OneToMany(mappedBy = "product", cascade = CascadeType.ALL)
    private List<Comment> comments;

    public ProductDto getDto() {
        // return new ProductDto(
        //         id,
        //         name,
        //         price,
        //         comments != null ? comments.size() : null
        // );

        return ProductDto.builder()
                .id(id)
                .name(name)
                .price(price)
                .countComment(comments != null ? comments.size() : null)
                .build();

        // ProductDto dto = new ProductDto();
        // dto.setId(id);
        // dto.setName(name);
        // dto.setPrice(price);
        // if (comments != null)
        // dto.setCountComment(comments.size());
        // return dto;
    }
}
