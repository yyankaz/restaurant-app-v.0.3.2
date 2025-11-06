package com.yyankaz.restaurant_app_v032.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

import java.time.LocalDateTime;
import java.util.List;

@Entity
public class OrderBasket {
    @Id
    private Long id;
    private LocalDateTime createdAt;
    private Double fullPrice;
    private List<OrderedDish> orderedDishes;
    private List<OrderedDrink> orderedDrinks;
    private User orderedBy;
}
