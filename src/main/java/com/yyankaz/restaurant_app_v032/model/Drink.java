package com.yyankaz.restaurant_app_v032.model;

import com.yyankaz.restaurant_app_v032.model.userflow.Admin;
import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.util.List;
import java.util.Set;

@Entity
@Data
public class Drink {
    @Id
    @GeneratedValue
    private Long id;
    @NotBlank
    private String drinkName;
    @DecimalMin(value = "0.00", inclusive = false, message = "Price must be greater than 0")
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
