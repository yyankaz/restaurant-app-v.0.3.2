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
public class Dish {
    @Id
    @GeneratedValue
    private Long id;
    @NotBlank
    private String dishName;
    @DecimalMin(value = "0.00", inclusive = false, message = "Price must be greater than 0")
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
