package com.yyankaz.restaurant_app_v032.model;

import jakarta.persistence.*;

import java.util.Set;

@Entity
public class DrinkCategory {
    @Id
    @GeneratedValue
    private Long id;
    private DrinkCategoryName drinkCategoryName;
    @ManyToOne
    private Menu menu;
    @OneToMany
    private Set<Drink> drinks;
}
