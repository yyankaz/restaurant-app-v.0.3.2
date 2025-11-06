package com.yyankaz.restaurant_app_v032.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class OrderedDish {
    @Id
    @GeneratedValue
    private Long id;
    private Integer dishQuantity = 1;
    private Double fullDishPrice;
    @ManyToOne
    private Dish dish;
    @ManyToOne
    private OrderBasket orderBasket;
}
