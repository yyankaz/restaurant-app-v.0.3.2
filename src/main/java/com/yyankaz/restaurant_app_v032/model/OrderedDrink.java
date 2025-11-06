package com.yyankaz.restaurant_app_v032.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import lombok.Data;

@Entity
@Data
public class OrderedDrink {
    @Id
    @GeneratedValue
    private Long id;
    @Min(value = 1, message = "Quantity must be 1 or greater")
    private Integer drinkQuantity = 1;
    @DecimalMin(value = "0.00", inclusive = false, message = "Price must be greater than 0")
    private Double fullDrinkPrice;
    @ManyToOne
    private Drink drink;
    @ManyToOne
    private OrderBasket orderBasket;
}
