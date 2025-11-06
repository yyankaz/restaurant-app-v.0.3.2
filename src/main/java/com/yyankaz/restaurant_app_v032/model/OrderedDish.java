package com.yyankaz.restaurant_app_v032.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class OrderedDish {
    @Id
    private Long id;
    private Integer dishQuantity = 1;
    private Double fullDishPrice;
    private Dish dish;
    private OrderBasket orderBasket;
}
