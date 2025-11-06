package com.yyankaz.restaurant_app_v032.model;

import com.yyankaz.restaurant_app_v032.model.userflow.Admin;
import jakarta.persistence.*;

import java.util.List;
import java.util.Set;

@Entity
public class Drink {
    @Id
    @GeneratedValue
    private Long id;
    private String drinkName;
    private Double drinkPrice;
    private String drinkDescription;
    private String drinkImageURL;
    @ManyToOne
    private Admin createdBy;
    @ManyToOne
    private DrinkCategory drinkCategory;
    @ManyToMany
    private Set<Ingredient> drinkIngredients;
    @OneToMany
    private List<OrderedDrink> orderedDrinks;
}
