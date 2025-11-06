package com.yyankaz.restaurant_app_v032.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class OrderedDrink {
    @Id
    private Long id;
    private Integer drinkQuantity = 1;
    private Double fullDrinkPrice;
    private Drink drink;
    private OrderBasket orderBasket;
}
