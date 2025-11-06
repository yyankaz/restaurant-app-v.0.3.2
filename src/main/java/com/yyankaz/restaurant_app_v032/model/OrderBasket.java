package com.yyankaz.restaurant_app_v032.model;

import com.yyankaz.restaurant_app_v032.model.userflow.User;
import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.List;

@Entity
public class OrderBasket {
    @Id
    @GeneratedValue
    private Long id;
    private LocalDateTime createdAt;
    private Double fullPrice;
    @OneToMany
    private List<OrderedDish> orderedDishes;
    @OneToMany
    private List<OrderedDrink> orderedDrinks;
    @ManyToOne
    private User orderedBy;
}
