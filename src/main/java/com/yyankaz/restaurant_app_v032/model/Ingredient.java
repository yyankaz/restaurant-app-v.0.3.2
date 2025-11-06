package com.yyankaz.restaurant_app_v032.model;

import com.yyankaz.restaurant_app_v032.model.userflow.Admin;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

import java.util.List;

@Entity
public class Ingredient {
    @Id
    private Long id;
    private String ingredientName;
    private Boolean isAlergic;
    private String ingredientimageURL;
    private Admin createdBy;
    private List<Dish> dishes;
    private List<Drink> drinks;
}
