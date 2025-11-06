package com.yyankaz.restaurant_app_v032.model;

import com.yyankaz.restaurant_app_v032.model.userflow.Admin;
import jakarta.persistence.*;

import java.util.List;
import java.util.Set;

@Entity
public class Dish {
    @Id
    @GeneratedValue
    private Long id;
    private String dishName;
    private Double dishPrice;
    private String dishDescription;
    private String dishImageURL;
    @ManyToOne
    private Admin createdBy;
    @ManyToOne
    private DishCategory dishCategory;
    @ManyToMany
    private Set<Ingredient> dishIngredients;
    @OneToMany
    private List<OrderedDish> orderedDishes;
}
