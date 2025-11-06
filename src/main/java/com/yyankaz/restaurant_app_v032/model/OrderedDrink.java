package com.yyankaz.restaurant_app_v032.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class OrderedDrink {
    @Id
    @GeneratedValue
    private Long id;
    private Integer drinkQuantity = 1;
    private Double fullDrinkPrice;
    @ManyToOne
    private Drink drink;
    @ManyToOne
    private OrderBasket orderBasket;
}
