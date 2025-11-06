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
public class OrderedDish {
    @Id
    @GeneratedValue
    private Long id;
    @Min(value = 1, message = "Quantity must be 1 or greater")
    private Integer dishQuantity = 1;
    @DecimalMin(value = "0.00", inclusive = false, message = "Price must be greater than 0")
    private Double fullDishPrice;
    @ManyToOne
    private Dish dish;
    @ManyToOne
    private OrderBasket orderBasket;
}
