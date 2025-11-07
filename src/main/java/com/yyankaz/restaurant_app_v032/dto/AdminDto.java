package com.yyankaz.restaurant_app_v032.dto;

import com.yyankaz.restaurant_app_v032.model.Dish;
import com.yyankaz.restaurant_app_v032.model.Drink;
import com.yyankaz.restaurant_app_v032.model.Ingredient;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class AdminDto extends UserDto{
    private List<Long> createdDishesId;
    private List<Long> createdDrinksId;
    private List<Long> createdIngredientsId;
}
