package com.yyankaz.restaurant_app_v032.model;

import com.yyankaz.restaurant_app_v032.model.userflow.Admin;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.util.List;

@Entity
@Data
public class Ingredient {
    @Id
    @GeneratedValue
    private Long id;
    @NotBlank
    private String ingredientName;
    private Boolean isAllergic = false;
    private String ingredientImageURL;
    @ManyToOne
    private Admin createdBy;
    @ManyToMany
    private List<Dish> dishes;
    @ManyToMany
    private List<Drink> drinks;
}
