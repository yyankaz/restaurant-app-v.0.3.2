package com.yyankaz.restaurant_app_v032.model;

import com.yyankaz.restaurant_app_v032.model.userflow.User;
import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Data
public class OrderBasket {
    @Id
    @GeneratedValue
    private Long id;
    private LocalDateTime createdAt;
    @DecimalMin(value = "0.00", inclusive = false, message = "Price must be greater than 0")
    private Double fullPrice;
    @OneToMany
    private List<OrderedDish> orderedDishes;
    @OneToMany
    private List<OrderedDrink> orderedDrinks;
    @ManyToOne
    private User orderedBy;
}
