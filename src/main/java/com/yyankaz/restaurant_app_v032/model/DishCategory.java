package com.yyankaz.restaurant_app_v032.model;

import jakarta.persistence.*;

import java.util.Set;

@Entity
public class DishCategory {
    @Id
    @GeneratedValue
    private Long id;
    private DishCategoryName dishCategoryName;
    @ManyToOne
    private Menu menu;
    @OneToMany
    private Set<Dish> dishes;
}
