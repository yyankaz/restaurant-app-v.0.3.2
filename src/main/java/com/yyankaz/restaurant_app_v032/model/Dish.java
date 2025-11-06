package com.yyankaz.restaurant_app_v032.model;

import com.yyankaz.restaurant_app_v032.model.userflow.Admin;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

import java.util.Set;

@Entity
public class Dish {
    @Id
    private Long id;
    private String dishName;
    private Double dishPrice;
    private String dishDescription;
    private String dishlmageURL;
    private Admin createdBy;
    private DishCategory dishCategory;
    private Set<Ingredient> dishingredients;
}
