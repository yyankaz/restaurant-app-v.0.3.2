package com.yyankaz.restaurant_app_v032.model;

import com.yyankaz.restaurant_app_v032.model.userflow.Admin;
import jakarta.persistence.*;

import java.util.List;

@Entity
public class Ingredient {
    @Id
    @GeneratedValue
    private Long id;
    private String ingredientName;
    private Boolean isAllergic;
    private String ingredientImageURL;
    @ManyToOne
    private Admin createdBy;
    @ManyToMany
    private List<Dish> dishes;
    @ManyToMany
    private List<Drink> drinks;
}
